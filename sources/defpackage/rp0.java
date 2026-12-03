package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Pair;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rp0 {
    public static final WeakHashMap k = new WeakHashMap();
    public static KeyStore l;
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String g;
    public String h;
    public rfd i;
    public gg2 j;

    public rp0(Context context, int i, long j) {
        this.a = context;
        this.b = i;
        this.c = j;
        f();
    }

    public static void a() {
        Context context = a.b;
        if (context == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            context.getSharedPreferences("2botbiometry_" + i, 0).edit().clear().apply();
        }
        k.clear();
    }

    public static rp0 b(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        WeakHashMap weakHashMap = k;
        rp0 rp0Var = (rp0) weakHashMap.get(pair);
        if (rp0Var == null) {
            rp0 rp0Var2 = new rp0(context, i, j);
            weakHashMap.put(pair, rp0Var2);
            return rp0Var2;
        }
        return rp0Var;
    }

    public static void c(Activity activity, int i, pic picVar) {
        int i2 = 0;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("2botbiometry_" + i, 0);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("_requested")) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(key.substring(0, key.length() - 10))));
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Long l2 = (Long) obj;
            rp0 b = b(activity, i, l2.longValue());
            if (b.e && b.f) {
                hashMap.put(l2, Boolean.valueOf(!b.d));
            }
        }
        if (arrayList.isEmpty()) {
            picVar.a(new ArrayList());
        } else {
            oj7.a0(i).a.c(new dt6(i, arrayList, hashMap, picVar));
        }
    }

    public final SecretKey d() {
        if (l == null) {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            l = keyStore;
            keyStore.load(null);
        }
        KeyStore keyStore2 = l;
        StringBuilder sb = new StringBuilder("9bot_");
        long j = this.c;
        sb.append(j);
        if (keyStore2.containsAlias(sb.toString())) {
            KeyStore keyStore3 = l;
            return (SecretKey) keyStore3.getKey("9bot_" + j, null);
        }
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(my6.n(j, "9bot_"), 3);
        builder.setBlockModes("CBC");
        builder.setEncryptionPaddings("PKCS7Padding");
        builder.setUserAuthenticationRequired(true);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            builder.setUserAuthenticationParameters(60, 2);
        }
        if (i >= 24) {
            builder.setInvalidatedByBiometricEnrollment(true);
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(builder.build());
        return keyGenerator.generateKey();
    }

    public final org.json.JSONObject e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rp0.e():org.json.JSONObject");
    }

    public final void f() {
        boolean z;
        SharedPreferences k2 = cq1.k(new StringBuilder("2botbiometry_"), this.b, this.a, 0);
        long j = this.c;
        this.g = k2.getString(String.valueOf(j), null);
        this.h = k2.getString(String.valueOf(j) + "_iv", null);
        boolean z2 = true;
        if (this.g != null) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (!z) {
            if (!k2.getBoolean(j + "_requested", false)) {
                z2 = false;
            }
        }
        this.f = z2;
        this.d = k2.getBoolean(j + "_disabled", false);
    }

    public final fk0 g(boolean z) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            SecretKey d = d();
            if (z) {
                cipher.init(2, d, new IvParameterSpec(Utilities.v(this.h)));
            } else {
                cipher.init(1, d);
            }
            return new fk0(cipher);
        } catch (Exception e) {
            ue4.g(e, true);
            return null;
        }
    }

    public final void h(String str, boolean z, String str2, kic kicVar) {
        fk0 fk0Var;
        int i;
        this.j = null;
        try {
            if (this.i == null) {
                this.i = new rfd(LaunchActivity.H1, ds.g(this.a), new pp0(this, (byte) 0));
            }
            fk0 g = g(z);
            TLRPC.User X1 = yg7.s1(this.b).X1(Long.valueOf(this.c));
            gk0 gk0Var = new gk0();
            gk0Var.a = lhc.r(X1);
            gk0Var.c = of6.M0(2131753741, null);
            gk0Var.d = (byte) 15;
            if (!TextUtils.isEmpty(str)) {
                gk0Var.b = str;
            }
            gk0 a = gk0Var.a();
            if (g != null) {
                Cipher cipher = g.b;
                if (!z && Build.VERSION.SDK_INT >= 30) {
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            this.g = null;
                        } else {
                            this.g = Utilities.f(cipher.doFinal(str2.getBytes(StandardCharsets.UTF_8)));
                            this.h = Utilities.f(cipher.getIV());
                        }
                        i();
                        kicVar.a(Boolean.TRUE, null, null);
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        g = g(z);
                    }
                }
            }
            if (g != null && Build.VERSION.SDK_INT < 30) {
                fk0Var = g;
            } else {
                fk0Var = null;
            }
            this.j = new gg2(kicVar, fk0Var, (byte) 3);
            if (g != null && (i = Build.VERSION.SDK_INT) < 30) {
                rfd rfdVar = this.i;
                rfdVar.getClass();
                int a2 = dzd.a(a, g);
                if ((a2 & 255) != 255) {
                    if (i < 30 && dzd.b(a2)) {
                        nf6.i("Crypto-based authentication is not supported for device credential prior to API 30.");
                        return;
                    } else {
                        rfdVar.F0(a, g);
                        return;
                    }
                }
                nf6.i("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
                return;
            }
            this.i.F0(a, null);
        } catch (Exception e2) {
            ue4.g(e2, true);
            kicVar.a(Boolean.FALSE, null, null);
        }
    }

    public final void i() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("2botbiometry_" + this.b, 0).edit();
        boolean z = this.f;
        long j = this.c;
        if (z) {
            edit.putBoolean(j + "_requested", true);
        } else {
            edit.remove(j + "_requested");
        }
        if (this.e) {
            String valueOf = String.valueOf(j);
            String str = this.g;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            edit.putString(valueOf, str);
            String str3 = String.valueOf(j) + "_iv";
            String str4 = this.h;
            if (str4 != null) {
                str2 = str4;
            }
            edit.putString(str3, str2);
        } else {
            edit.remove(String.valueOf(j));
            edit.remove(String.valueOf(j) + "_iv");
        }
        if (this.d) {
            edit.putBoolean(j + "_disabled", true);
        } else {
            edit.remove(j + "_disabled");
        }
        edit.apply();
    }

    public final void j(String str, final String str2, final st stVar) {
        h(str, false, str2, new kic() {
            @Override
            public final void a(Object obj, Object obj2, Object obj3) {
                String str3 = str2;
                Boolean bool = (Boolean) obj;
                ek0 ek0Var = (ek0) obj2;
                fk0 fk0Var = (fk0) obj3;
                rp0 rp0Var = rp0.this;
                rp0Var.getClass();
                if (ek0Var != null) {
                    try {
                        if (TextUtils.isEmpty(str3)) {
                            rp0Var.g = null;
                            rp0Var.h = null;
                        } else {
                            if (Build.VERSION.SDK_INT >= 30) {
                                fk0Var = rp0Var.g(false);
                            }
                            if (fk0Var != null) {
                                Cipher cipher = fk0Var.b;
                                rp0Var.g = Utilities.f(cipher.doFinal(str3.getBytes(StandardCharsets.UTF_8)));
                                rp0Var.h = Utilities.f(cipher.getIV());
                            } else {
                                throw new RuntimeException("No cryptoObject found");
                            }
                        }
                        rp0Var.i();
                    } catch (Exception e) {
                        ue4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                stVar.a(bool);
            }
        });
    }
}
