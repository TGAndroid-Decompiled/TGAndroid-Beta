package defpackage;

import android.view.View;
public final class jka implements yu3 {
    public final byte a;
    public final int[] b;
    public final ut7 c;
    public final View d;

    public jka(ut7 ut7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ut7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                ((qla) ut7Var).F0((tla) view, iArr, f / 1000.0f);
                return;
            default:
                ((yka) ut7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
