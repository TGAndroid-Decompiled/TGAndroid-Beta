package defpackage;

import android.os.SystemClock;
import android.view.View;
public final class gn {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final k93 g;
    public boolean h;
    public long i;
    public int j;

    public gn(View view, long j, k93 k93Var) {
        this.f = (short) 200;
        k93 k93Var2 = k93.f;
        this.a = view;
        this.f = (int) j;
        this.g = k93Var;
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
            float a = igf.a(((float) (elapsedRealtime - this.i)) / ((float) j), 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                k93 k93Var = this.g;
                if (k93Var == null) {
                    this.c = mr2.f(a, i2, i3);
                } else {
                    this.c = mr2.f(k93Var.getInterpolation(a), i2, i3);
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

    public gn(View view) {
        this.f = (short) 200;
        this.g = k93.f;
        this.a = view;
        this.e = true;
    }

    public gn(View view, long j, k93 k93Var, int i) {
        this.f = (short) 200;
        k93 k93Var2 = k93.f;
        this.a = view;
        this.f = (int) j;
        this.g = k93Var;
        this.e = true;
    }

    public gn(Runnable runnable, long j, k93 k93Var) {
        this.f = (short) 200;
        k93 k93Var2 = k93.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = k93Var;
        this.e = true;
    }
}
