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
    public final m93 g;
    public boolean h;
    public long i;
    public int j;

    public gn(View view, long j, m93 m93Var) {
        this.f = (short) 200;
        m93 m93Var2 = m93.f;
        this.a = view;
        this.f = (int) j;
        this.g = m93Var;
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
            float a = qhf.a(((float) (elapsedRealtime - this.i)) / ((float) j), 0.0f, 1.0f);
            if (elapsedRealtime - this.i >= 0) {
                int i2 = this.j;
                int i3 = this.d;
                m93 m93Var = this.g;
                if (m93Var == null) {
                    this.c = or2.f(a, i2, i3);
                } else {
                    this.c = or2.f(m93Var.getInterpolation(a), i2, i3);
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
        this.g = m93.f;
        this.a = view;
        this.e = true;
    }

    public gn(View view, long j, m93 m93Var, int i) {
        this.f = (short) 200;
        m93 m93Var2 = m93.f;
        this.a = view;
        this.f = (int) j;
        this.g = m93Var;
        this.e = true;
    }

    public gn(Runnable runnable, long j, m93 m93Var) {
        this.f = (short) 200;
        m93 m93Var2 = m93.f;
        this.b = runnable;
        this.f = (int) j;
        this.g = m93Var;
        this.e = true;
    }
}
