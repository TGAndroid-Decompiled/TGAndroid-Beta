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
public final class or0 {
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
    public g4a i;
    public vi2 j;

    public or0(Context context, int i, long j) {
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

    public static or0 b(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        WeakHashMap weakHashMap = k;
        or0 or0Var = (or0) weakHashMap.get(pair);
        if (or0Var == null) {
            or0 or0Var2 = new or0(context, i, j);
            weakHashMap.put(pair, or0Var2);
            return or0Var2;
        }
        return or0Var;
    }

    public static void c(Activity activity, int i, qhe qheVar) {
        int i2 = 0;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("2botbiometry_" + i, 0);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("_requested")) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(key.substring(0, key.length() - 10))));
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Long l2 = (Long) obj;
            or0 b = b(activity, i, l2.longValue());
            if (b.e && b.f) {
                hashMap.put(l2, Boolean.valueOf(!b.d));
            }
        }
        if (arrayList.isEmpty()) {
            qheVar.a(new ArrayList());
        } else {
            at7.b0(i).a.b(new n27(i, arrayList, hashMap, qheVar));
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
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(qz6.m(j, "9bot_"), 3);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or0.e():org.json.JSONObject");
    }

    public final void f() {
        boolean z;
        SharedPreferences l2 = xr1.l(new StringBuilder("2botbiometry_"), this.b, this.a, 0);
        long j = this.c;
        this.g = l2.getString(String.valueOf(j), null);
        this.h = l2.getString(String.valueOf(j) + "_iv", null);
        boolean z2 = true;
        if (this.g != null) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (!z) {
            if (!l2.getBoolean(j + "_requested", false)) {
                z2 = false;
            }
        }
        this.f = z2;
        this.d = l2.getBoolean(j + "_disabled", false);
    }

    public final zl0 g(boolean z) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            SecretKey d = d();
            if (z) {
                cipher.init(2, d, new IvParameterSpec(Utilities.v(this.h)));
            } else {
                cipher.init(1, d);
            }
            return new zl0(cipher);
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public final void h(String str, boolean z, String str2, lhe lheVar) {
        zl0 zl0Var;
        int i;
        this.j = null;
        try {
            if (this.i == null) {
                this.i = new g4a(LaunchActivity.N1, te.k(this.a), new mr0(this, (byte) 0));
            }
            zl0 g = g(z);
            TLRPC.User b2 = kq7.w1(this.b).b2(Long.valueOf(this.c));
            am0 am0Var = new am0();
            am0Var.a = zfe.r(b2);
            am0Var.c = qo6.M0(2131753710, null);
            am0Var.d = (byte) 15;
            if (!TextUtils.isEmpty(str)) {
                am0Var.b = str;
            }
            am0 a = am0Var.a();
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
                        lheVar.a(Boolean.TRUE, null, null);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        g = g(z);
                    }
                }
            }
            if (g != null && Build.VERSION.SDK_INT < 30) {
                zl0Var = g;
            } else {
                zl0Var = null;
            }
            this.j = new vi2(lheVar, zl0Var, (byte) 5);
            if (g != null && (i = Build.VERSION.SDK_INT) < 30) {
                g4a g4aVar = this.i;
                g4aVar.getClass();
                int a2 = b0g.a(a, g);
                if ((a2 & 255) != 255) {
                    if (i < 30 && b0g.b(a2)) {
                        po6.j("Crypto-based authentication is not supported for device credential prior to API 30.");
                        return;
                    } else {
                        g4aVar.u(a, g);
                        return;
                    }
                }
                po6.j("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
                return;
            }
            this.i.u(a, null);
        } catch (Exception e2) {
            mk4.g(e2, true);
            lheVar.a(Boolean.FALSE, null, null);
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

    public final void j(String str, final String str2, final vo7 vo7Var) {
        h(str, false, str2, new lhe() {
            @Override
            public final void a(Object obj, Object obj2, Object obj3) {
                String str3 = str2;
                Boolean bool = (Boolean) obj;
                yl0 yl0Var = (yl0) obj2;
                zl0 zl0Var = (zl0) obj3;
                or0 or0Var = or0.this;
                or0Var.getClass();
                if (yl0Var != null) {
                    try {
                        if (TextUtils.isEmpty(str3)) {
                            or0Var.g = null;
                            or0Var.h = null;
                        } else {
                            if (Build.VERSION.SDK_INT >= 30) {
                                zl0Var = or0Var.g(false);
                            }
                            if (zl0Var != null) {
                                Cipher cipher = zl0Var.b;
                                or0Var.g = Utilities.f(cipher.doFinal(str3.getBytes(StandardCharsets.UTF_8)));
                                or0Var.h = Utilities.f(cipher.getIV());
                            } else {
                                throw new RuntimeException("No cryptoObject found");
                            }
                        }
                        or0Var.i();
                    } catch (Exception e) {
                        mk4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                vo7Var.a(bool);
            }
        });
    }
}
