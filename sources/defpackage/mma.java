package defpackage;

import android.view.View;
public final class mma implements rv3 {
    public final byte a;
    public final int[] b;
    public final ov7 c;
    public final View d;

    public mma(ov7 ov7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ov7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(nza nzaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                ((una) ov7Var).F0((xna) view, iArr, f / 1000.0f);
                return;
            default:
                ((bna) ov7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
