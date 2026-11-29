package defpackage;

import android.content.SharedPreferences;
public final class in0 {
    public final String a;
    public final boolean b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;

    public in0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final void a() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            if (!this.c) {
                SharedPreferences sharedPreferences = sea.a;
                this.d = sharedPreferences.contains(this.a);
                this.e = sharedPreferences.getBoolean(this.a, this.b);
                this.c = true;
            }
        }
    }

    public final synchronized boolean b() {
        boolean z;
        if (!this.c) {
            SharedPreferences sharedPreferences = sea.a;
            this.d = sharedPreferences.contains(this.a);
            this.e = sharedPreferences.getBoolean(this.a, this.b);
            this.c = true;
        }
        z = !this.e;
        this.e = z;
        this.d = true;
        this.c = true;
        sea.a.edit().putBoolean(this.a, z).apply();
        return z;
    }
}
