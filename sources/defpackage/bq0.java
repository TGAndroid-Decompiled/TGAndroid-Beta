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
public final class bq0 {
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
    public vx9 i;
    public xg2 j;

    public bq0(Context context, int i, long j) {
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

    public static bq0 b(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        WeakHashMap weakHashMap = k;
        bq0 bq0Var = (bq0) weakHashMap.get(pair);
        if (bq0Var == null) {
            bq0 bq0Var2 = new bq0(context, i, j);
            weakHashMap.put(pair, bq0Var2);
            return bq0Var2;
        }
        return bq0Var;
    }

    public static void c(Activity activity, int i, cqc cqcVar) {
        int i2 = 0;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("2botbiometry_" + i, 0);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("_requested")) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(key.substring(0, key.length() - 10))));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Long l2 = (Long) obj;
            bq0 b = b(activity, i, l2.longValue());
            if (b.e && b.f) {
                hashMap.put(l2, Boolean.valueOf(!b.d));
            }
        }
        if (arrayList.isEmpty()) {
            cqcVar.a(new ArrayList());
        } else {
            en7.a0(i).a.b(new rw6(i, arrayList, hashMap, cqcVar));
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
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(j47.n(j, "9bot_"), 3);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq0.e():org.json.JSONObject");
    }

    public final void f() {
        boolean z;
        SharedPreferences o = xr1.o(new StringBuilder("2botbiometry_"), this.b, this.a, 0);
        long j = this.c;
        this.g = o.getString(String.valueOf(j), null);
        this.h = o.getString(String.valueOf(j) + "_iv", null);
        boolean z2 = true;
        if (this.g != null) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (!z) {
            if (!o.getBoolean(j + "_requested", false)) {
                z2 = false;
            }
        }
        this.f = z2;
        this.d = o.getBoolean(j + "_disabled", false);
    }

    public final qk0 g(boolean z) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            SecretKey d = d();
            if (z) {
                cipher.init(2, d, new IvParameterSpec(Utilities.v(this.h)));
            } else {
                cipher.init(1, d);
            }
            return new qk0(cipher);
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }

    public final void h(String str, boolean z, String str2, xpc xpcVar) {
        qk0 qk0Var;
        int i;
        this.j = null;
        try {
            if (this.i == null) {
                this.i = new vx9(LaunchActivity.L1, td.g(this.a), new zp0(this, (byte) 0));
            }
            qk0 g = g(z);
            TLRPC.User Z1 = pk7.u1(this.b).Z1(Long.valueOf(this.c));
            rk0 rk0Var = new rk0();
            rk0Var.a = moc.r(Z1);
            rk0Var.c = wi6.M0(2131753742, null);
            rk0Var.d = (byte) 15;
            if (!TextUtils.isEmpty(str)) {
                rk0Var.b = str;
            }
            rk0 a = rk0Var.a();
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
                        xpcVar.a(Boolean.TRUE, null, null);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        g = g(z);
                    }
                }
            }
            if (g != null && Build.VERSION.SDK_INT < 30) {
                qk0Var = g;
            } else {
                qk0Var = null;
            }
            this.j = new xg2(xpcVar, qk0Var, (byte) 3);
            if (g != null && (i = Build.VERSION.SDK_INT) < 30) {
                vx9 vx9Var = this.i;
                vx9Var.getClass();
                int a2 = c6e.a(a, g);
                if ((a2 & 255) != 255) {
                    if (i < 30 && c6e.b(a2)) {
                        vi6.i("Crypto-based authentication is not supported for device credential prior to API 30.");
                        return;
                    } else {
                        vx9Var.Y(a, g);
                        return;
                    }
                }
                vi6.i("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
                return;
            }
            this.i.Y(a, null);
        } catch (Exception e2) {
            zf4.g(e2, true);
            xpcVar.a(Boolean.FALSE, null, null);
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

    public final void j(String str, final String str2, final rd rdVar) {
        h(str, false, str2, new xpc() {
            @Override
            public final void a(Object obj, Object obj2, Object obj3) {
                String str3 = str2;
                Boolean bool = (Boolean) obj;
                pk0 pk0Var = (pk0) obj2;
                qk0 qk0Var = (qk0) obj3;
                bq0 bq0Var = bq0.this;
                bq0Var.getClass();
                if (pk0Var != null) {
                    try {
                        if (TextUtils.isEmpty(str3)) {
                            bq0Var.g = null;
                            bq0Var.h = null;
                        } else {
                            if (Build.VERSION.SDK_INT >= 30) {
                                qk0Var = bq0Var.g(false);
                            }
                            if (qk0Var != null) {
                                Cipher cipher = qk0Var.b;
                                bq0Var.g = Utilities.f(cipher.doFinal(str3.getBytes(StandardCharsets.UTF_8)));
                                bq0Var.h = Utilities.f(cipher.getIV());
                            } else {
                                throw new RuntimeException("No cryptoObject found");
                            }
                        }
                        bq0Var.i();
                    } catch (Exception e) {
                        zf4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                rdVar.a(bool);
            }
        });
    }
}
