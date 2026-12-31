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
public final class iq0 {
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
    public jt2 i;
    public ye2 j;

    public iq0(Context context, int i, long j) {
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

    public static iq0 b(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        WeakHashMap weakHashMap = k;
        iq0 iq0Var = (iq0) weakHashMap.get(pair);
        if (iq0Var == null) {
            iq0 iq0Var2 = new iq0(context, i, j);
            weakHashMap.put(pair, iq0Var2);
            return iq0Var2;
        }
        return iq0Var;
    }

    public static void c(Activity activity, int i, yjf yjfVar) {
        int i2 = 0;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("2botbiometry_" + i, 0);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("_requested")) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(key.substring(0, key.length() - 10))));
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Long l2 = (Long) obj;
            iq0 b = b(activity, i, l2.longValue());
            if (b.e && b.f) {
                hashMap.put(l2, Boolean.valueOf(!b.d));
            }
        }
        if (arrayList.isEmpty()) {
            yjfVar.a(new ArrayList());
        } else {
            wi7.c0(i).a.b(new jt6(i, arrayList, hashMap, yjfVar));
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
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(zo6.n(j, "9bot_"), 3);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iq0.e():org.json.JSONObject");
    }

    public final void f() {
        boolean z;
        SharedPreferences l2 = vp1.l(new StringBuilder("2botbiometry_"), this.b, this.a, 0);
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

    public final zk0 g(boolean z) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            SecretKey d = d();
            if (z) {
                cipher.init(2, d, new IvParameterSpec(Utilities.w(this.h)));
            } else {
                cipher.init(1, d);
            }
            return new zk0(cipher);
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public final void h(String str, boolean z, String str2, tjf tjfVar) {
        zk0 zk0Var;
        int i;
        this.j = null;
        try {
            if (this.i == null) {
                this.i = new jt2(LaunchActivity.N1, re.k(this.a), new gq0(this, (byte) 0));
            }
            zk0 g = g(z);
            s8d b2 = gg7.w1(this.b).b2(Long.valueOf(this.c));
            al0 al0Var = new al0();
            al0Var.a = iif.r(b2);
            al0Var.c = rf6.M0(2131753710, null);
            al0Var.d = (byte) 15;
            if (!TextUtils.isEmpty(str)) {
                al0Var.b = str;
            }
            al0 a = al0Var.a();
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
                        tjfVar.a(Boolean.TRUE, null, null);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        g = g(z);
                    }
                }
            }
            if (g != null && Build.VERSION.SDK_INT < 30) {
                zk0Var = g;
            } else {
                zk0Var = null;
            }
            this.j = new ye2(tjfVar, zk0Var, (byte) 5);
            if (g != null && (i = Build.VERSION.SDK_INT) < 30) {
                jt2 jt2Var = this.i;
                jt2Var.getClass();
                int a2 = a2h.a(a, g);
                if ((a2 & 255) != 255) {
                    if (i < 30 && a2h.b(a2)) {
                        qf6.j("Crypto-based authentication is not supported for device credential prior to API 30.");
                        return;
                    } else {
                        jt2Var.b(a, g);
                        return;
                    }
                }
                qf6.j("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
                return;
            }
            this.i.b(a, null);
        } catch (Exception e2) {
            qe4.g(e2, true);
            tjfVar.a(Boolean.FALSE, null, null);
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

    public final void j(String str, final String str2, final se7 se7Var) {
        h(str, false, str2, new tjf() {
            @Override
            public final void a(Object obj, Object obj2, Object obj3) {
                String str3 = str2;
                Boolean bool = (Boolean) obj;
                yk0 yk0Var = (yk0) obj2;
                zk0 zk0Var = (zk0) obj3;
                iq0 iq0Var = iq0.this;
                iq0Var.getClass();
                if (yk0Var != null) {
                    try {
                        if (TextUtils.isEmpty(str3)) {
                            iq0Var.g = null;
                            iq0Var.h = null;
                        } else {
                            if (Build.VERSION.SDK_INT >= 30) {
                                zk0Var = iq0Var.g(false);
                            }
                            if (zk0Var != null) {
                                Cipher cipher = zk0Var.b;
                                iq0Var.g = Utilities.f(cipher.doFinal(str3.getBytes(StandardCharsets.UTF_8)));
                                iq0Var.h = Utilities.f(cipher.getIV());
                            } else {
                                throw new RuntimeException("No cryptoObject found");
                            }
                        }
                        iq0Var.i();
                    } catch (Exception e) {
                        qe4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                se7Var.a(bool);
            }
        });
    }
}
