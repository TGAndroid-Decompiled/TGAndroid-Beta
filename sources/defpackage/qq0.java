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
import org.telegram.ui.LaunchActivity;
public final class qq0 {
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
    public i75 i;
    public jg2 j;

    public qq0(Context context, int i, long j) {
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

    public static qq0 b(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        WeakHashMap weakHashMap = k;
        qq0 qq0Var = (qq0) weakHashMap.get(pair);
        if (qq0Var == null) {
            qq0 qq0Var2 = new qq0(context, i, j);
            weakHashMap.put(pair, qq0Var2);
            return qq0Var2;
        }
        return qq0Var;
    }

    public static void c(Activity activity, int i, d8f d8fVar) {
        int i2 = 0;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("2botbiometry_" + i, 0);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("_requested")) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(key.substring(0, key.length() - 10))));
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Long l2 = (Long) obj;
            qq0 b = b(activity, i, l2.longValue());
            if (b.e && b.f) {
                hashMap.put(l2, Boolean.valueOf(!b.d));
            }
        }
        if (arrayList.isEmpty()) {
            d8fVar.a(new ArrayList());
        } else {
            xl7.b0(i).a.b(new qv6(i, arrayList, hashMap, d8fVar));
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
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(ss6.n(j, "9bot_"), 3);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq0.e():org.json.JSONObject");
    }

    public final void f() {
        boolean z;
        SharedPreferences l2 = mq1.l(new StringBuilder("2botbiometry_"), this.b, this.a, 0);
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

    public final fl0 g(boolean z) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            SecretKey d = d();
            if (z) {
                cipher.init(2, d, new IvParameterSpec(Utilities.w(this.h)));
            } else {
                cipher.init(1, d);
            }
            return new fl0(cipher);
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public final void h(String str, boolean z, String str2, y7f y7fVar) {
        fl0 fl0Var;
        int i;
        this.j = null;
        try {
            if (this.i == null) {
                this.i = new i75(LaunchActivity.N1, pe.k(this.a), new oq0(this, (byte) 0));
            }
            fl0 g = g(z);
            qzc b2 = gj7.w1(this.b).b2(Long.valueOf(this.c));
            gl0 gl0Var = new gl0();
            gl0Var.a = n6f.r(b2);
            gl0Var.c = ki6.M0(2131753710, null);
            gl0Var.d = (byte) 15;
            if (!TextUtils.isEmpty(str)) {
                gl0Var.b = str;
            }
            gl0 a = gl0Var.a();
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
                        y7fVar.a(Boolean.TRUE, null, null);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        g = g(z);
                    }
                }
            }
            if (g != null && Build.VERSION.SDK_INT < 30) {
                fl0Var = g;
            } else {
                fl0Var = null;
            }
            this.j = new jg2(y7fVar, fl0Var, (byte) 5);
            if (g != null && (i = Build.VERSION.SDK_INT) < 30) {
                i75 i75Var = this.i;
                i75Var.getClass();
                int a2 = rqg.a(a, g);
                if ((a2 & 255) != 255) {
                    if (i < 30 && rqg.b(a2)) {
                        ji6.l("Crypto-based authentication is not supported for device credential prior to API 30.");
                        return;
                    } else {
                        i75Var.u(a, g);
                        return;
                    }
                }
                ji6.l("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
                return;
            }
            this.i.u(a, null);
        } catch (Exception e2) {
            tg4.g(e2, true);
            y7fVar.a(Boolean.FALSE, null, null);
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

    public final void j(String str, final String str2, final sh7 sh7Var) {
        h(str, false, str2, new y7f() {
            @Override
            public final void a(Object obj, Object obj2, Object obj3) {
                String str3 = str2;
                Boolean bool = (Boolean) obj;
                el0 el0Var = (el0) obj2;
                fl0 fl0Var = (fl0) obj3;
                qq0 qq0Var = qq0.this;
                qq0Var.getClass();
                if (el0Var != null) {
                    try {
                        if (TextUtils.isEmpty(str3)) {
                            qq0Var.g = null;
                            qq0Var.h = null;
                        } else {
                            if (Build.VERSION.SDK_INT >= 30) {
                                fl0Var = qq0Var.g(false);
                            }
                            if (fl0Var != null) {
                                Cipher cipher = fl0Var.b;
                                qq0Var.g = Utilities.f(cipher.doFinal(str3.getBytes(StandardCharsets.UTF_8)));
                                qq0Var.h = Utilities.f(cipher.getIV());
                            } else {
                                throw new RuntimeException("No cryptoObject found");
                            }
                        }
                        qq0Var.i();
                    } catch (Exception e) {
                        tg4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                sh7Var.a(bool);
            }
        });
    }
}
