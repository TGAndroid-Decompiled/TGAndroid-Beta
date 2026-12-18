package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;
public final class kj0 {
    public static kj0 m;
    public String a;
    public int b;
    public String c;
    public String d;
    public long e;
    public String f;
    public boolean h;
    public boolean j;
    public float k;
    public HttpGetFileTask l;
    public boolean g = true;
    public final ij0 i = new ij0(this, (byte) 0);

    public kj0() {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("beta", 0);
        this.a = sharedPreferences.getString("version", null);
        this.b = sharedPreferences.getInt("versionCode", 0);
        this.c = sharedPreferences.getString("changelog", null);
        this.d = sharedPreferences.getString("path", null);
        this.e = sharedPreferences.getLong("lastCheck", 0L);
        if (d() < this.b && (TextUtils.isEmpty(this.d) || new File(this.d).exists())) {
            return;
        }
        this.a = null;
        this.b = 0;
        this.d = null;
        this.c = null;
        this.e = 0L;
        f();
    }

    public static String c() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionName;
        } catch (Exception e) {
            pj4.g(e, true);
            return "";
        }
    }

    public static int d() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            pj4.g(e, true);
            return 0;
        }
    }

    public static kj0 e() {
        kj0 kj0Var = m;
        if (kj0Var == null) {
            kj0 kj0Var2 = new kj0();
            m = kj0Var2;
            return kj0Var2;
        }
        return kj0Var;
    }

    public final void a(Runnable runnable, boolean z) {
        long j;
        if (!this.h) {
            if (this.g) {
                z = true;
            }
            if (!z) {
                long currentTimeMillis = System.currentTimeMillis() - this.e;
                if (a.x) {
                    j = 86400000;
                } else {
                    boolean z2 = g31.a;
                    j = 1200000;
                }
                if (currentTimeMillis < j) {
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
            }
            this.h = true;
            this.g = false;
            new st5(new x0(this, runnable, (byte) 4)).execute("null");
        }
    }

    public final void b(boolean z) {
        if (!this.j && TextUtils.isEmpty(this.d)) {
            this.j = true;
            this.k = 0.0f;
            v18.e().k(v18.W4, new Object[0]);
            if (TextUtils.isEmpty(this.f)) {
                if (!z) {
                    a(new ij0(this, (byte) 1), true);
                    return;
                } else {
                    this.j = false;
                    return;
                }
            }
            HttpGetFileTask overrideExtension = new HttpGetFileTask(new yvc(this) {
                public final kj0 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    kj0 kj0Var = this.b;
                    switch (b) {
                        case 0:
                            cm.f3(new n40(kj0Var, (File) obj, (byte) 8));
                            return;
                        default:
                            kj0Var.k = ((Float) obj).floatValue();
                            v18.e().k(300, new Object[0]);
                            return;
                    }
                }
            }, new yvc(this) {
                public final kj0 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    kj0 kj0Var = this.b;
                    switch (b) {
                        case 0:
                            cm.f3(new n40(kj0Var, (File) obj, (byte) 8));
                            return;
                        default:
                            kj0Var.k = ((Float) obj).floatValue();
                            v18.e().k(300, new Object[0]);
                            return;
                    }
                }
            }).setOverrideExtension("apk");
            this.l = overrideExtension;
            overrideExtension.execute(this.f);
        }
    }

    public final void f() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("beta", 0).edit();
        if (TextUtils.isEmpty(this.a)) {
            edit.remove("version");
        } else {
            edit.putString("version", this.a);
        }
        if (TextUtils.isEmpty(this.c)) {
            edit.remove("changelog");
        } else {
            edit.putString("changelog", this.c);
        }
        int i = this.b;
        if (i == 0) {
            edit.remove("versionCode");
        } else {
            edit.putInt("versionCode", i);
        }
        if (TextUtils.isEmpty(this.d)) {
            edit.remove("path");
        } else {
            edit.putString("path", this.d);
        }
        long j = this.e;
        if (j == 0) {
            edit.remove("lastCheck");
        } else {
            edit.putLong("lastCheck", j);
        }
        edit.apply();
    }
}
