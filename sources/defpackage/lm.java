package defpackage;

import android.os.SystemClock;
import android.view.View;
public final class lm {
    public final View a;
    public final Runnable b;
    public int c;
    public int d;
    public boolean e;
    public final short f;
    public final r53 g;
    public boolean h;
    public long i;
    public int j;

    public lm(View view, long j, r53 r53Var) {
        this.f = (short) 200;
        r53 r53Var2 = r53.f;
        this.a = view;
        this.f = (int) j;
        this.g = r53Var;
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
            float a = owe.a(((float) (elapsedRealtime - this.i)) / ((float) j), 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                r53 r53Var = this.g;
                if (r53Var == null) {
                    this.c = co2.f(a, i2, i3);
                } else {
                    this.c = co2.f(r53Var.getInterpolation(a), i2, i3);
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

    public lm(View view) {
        this.f = (short) 200;
        this.g = r53.f;
        this.a = view;
        this.e = true;
    }

    public lm(View view, long j, r53 r53Var, int i) {
        this.f = (short) 200;
        r53 r53Var2 = r53.f;
        this.a = view;
        this.f = (int) j;
        this.g = r53Var;
        this.e = true;
    }

    public lm(Runnable runnable, long j, r53 r53Var) {
        this.f = (short) 200;
        r53 r53Var2 = r53.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = r53Var;
        this.e = true;
    }
}
