package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class mjb extends g4d {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final FrameLayout d;
    public final mkb e;

    public mjb(mkb mkbVar, boolean z, boolean z2, boolean z3, FrameLayout frameLayout) {
        this.e = mkbVar;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = frameLayout;
    }

    @Override
    public final View d(int i) {
        mkb mkbVar = this.e;
        if (mkbVar.r0) {
            return mkbVar.m0;
        }
        if (this.a) {
            if (i != 0) {
                i--;
            }
            return this.d;
        }
        if (this.b) {
            if (i == 0) {
                return mkbVar.m0;
            }
            i--;
        }
        if (this.c && i == 0) {
            return mkbVar.n0;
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
