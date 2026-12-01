package defpackage;

import android.view.View;
public final class aia implements zt3 {
    public final byte a;
    public final int[] b;
    public final jr7 c;
    public final View d;

    public aia(jr7 jr7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = jr7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                ((ija) jr7Var).F0((lja) view, iArr, f / 1000.0f);
                return;
            default:
                ((qia) jr7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
