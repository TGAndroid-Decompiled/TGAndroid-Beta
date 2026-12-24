package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class lkb extends r5d {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final FrameLayout d;
    public final llb e;

    public lkb(llb llbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = llbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override
    public final View d(int i) {
        llb llbVar = this.e;
        if (llbVar.r0) {
            return llbVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return llbVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return llbVar.n0;
        }
        return this.d;
    }

    @Override
    public final int e() {
        if (this.e.r0) {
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
