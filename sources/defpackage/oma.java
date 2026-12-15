package defpackage;

import android.view.View;
public final class oma implements rv3 {
    public final byte a;
    public final int[] b;
    public final qv7 c;
    public final View d;

    public oma(qv7 qv7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(pza pzaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ((wna) qv7Var).F0((zna) view, iArr, f / 1000.0f);
                return;
            default:
                ((dna) qv7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
