package defpackage;

import android.os.SystemClock;
import android.view.View;
public final class tl {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final k63 g;
    public boolean h;
    public long i;
    public int j;

    public tl(View view, long j, k63 k63Var) {
        this.f = (short) 200;
        k63 k63Var2 = k63.f;
        this.a = view;
        this.f = (int) j;
        this.g = k63Var;
        this.e = true;
    }

    public final int a(int i, boolean z) {
        long j = this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && j > 0 && !this.e) {
            if (this.d != i) {
                this.h = true;
                this.d = i;
                this.j = this.c;
                this.i = elapsedRealtime;
            }
        } else {
            this.d = i;
            this.c = i;
            this.h = false;
            this.e = false;
        }
        if (this.h) {
            float a = yze.a(((float) (elapsedRealtime - this.i)) / ((float) j), 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                k63 k63Var = this.g;
                if (k63Var == null) {
                    this.c = mo2.f(a, i2, i3);
                } else {
                    this.c = mo2.f(k63Var.getInterpolation(a), i2, i3);
                }
            }
            if (a >= 1.0f) {
                this.h = false;
            } else {
                View view = this.a;
                if (view != null) {
                    view.invalidate();
                }
                Runnable runnable = this.b;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
        return this.c;
    }

    public tl(View view) {
        this.f = (short) 200;
        this.g = k63.f;
        this.a = view;
        this.e = true;
    }

    public tl(View view, long j, k63 k63Var, int i) {
        this.f = (short) 200;
        k63 k63Var2 = k63.f;
        this.a = view;
        this.f = (int) j;
        this.g = k63Var;
        this.e = true;
    }

    public tl(Runnable runnable, long j, k63 k63Var) {
        this.f = (short) 200;
        k63 k63Var2 = k63.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = k63Var;
        this.e = true;
    }
}
