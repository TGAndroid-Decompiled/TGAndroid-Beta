package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class p3b extends plc {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final FrameLayout d;
    public final q4b e;

    public p3b(q4b q4bVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = q4bVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override
    public final View d(int i) {
        q4b q4bVar = this.e;
        if (q4bVar.o0) {
            return q4bVar.j0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return q4bVar.j0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return q4bVar.k0;
        }
        return this.d;
    }

    @Override
    public final int e() {
        if (this.e.o0) {
            return 1;
        }
        return (this.a ? 1 : 0) + (this.b ? 1 : 0) + (this.c ? 1 : 0);
    }

    @Override
    public final int h(int i) {
        return i;
    }

    @Override
    public final void b(View view, int i, int i2) {
    }
}
