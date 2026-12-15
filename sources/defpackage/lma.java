package defpackage;

import android.view.View;
public final class lma implements qv3 {
    public final byte a;
    public final int[] b;
    public final nv7 c;
    public final View d;

    public lma(nv7 nv7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ((tna) nv7Var).F0((wna) view, iArr, f / 1000.0f);
                return;
            default:
                ((ana) nv7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
