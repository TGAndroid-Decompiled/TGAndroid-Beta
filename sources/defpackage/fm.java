package defpackage;

import android.os.SystemClock;
import android.view.View;
public final class fm {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final f73 g;
    public boolean h;
    public long i;
    public int j;

    public fm(View view, long j, f73 f73Var) {
        this.f = (short) 200;
        f73 f73Var2 = f73.f;
        this.a = view;
        this.f = (int) j;
        this.g = f73Var;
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
            float a = m4f.a(((float) (elapsedRealtime - this.i)) / ((float) j), 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                f73 f73Var = this.g;
                if (f73Var == null) {
                    this.c = hp2.f(a, i2, i3);
                } else {
                    this.c = hp2.f(f73Var.getInterpolation(a), i2, i3);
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

    public fm(View view) {
        this.f = (short) 200;
        this.g = f73.f;
        this.a = view;
        this.e = true;
    }

    public fm(View view, long j, f73 f73Var, int i) {
        this.f = (short) 200;
        f73 f73Var2 = f73.f;
        this.a = view;
        this.f = (int) j;
        this.g = f73Var;
        this.e = true;
    }

    public fm(Runnable runnable, long j, f73 f73Var) {
        this.f = (short) 200;
        f73 f73Var2 = f73.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = f73Var;
        this.e = true;
    }
}
