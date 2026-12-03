package defpackage;

import android.view.View;
public final class qia implements su3 {
    public final byte a;
    public final int[] b;
    public final zr7 c;
    public final View d;

    public qia(zr7 zr7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = zr7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ((yja) zr7Var).F0((bka) view, iArr, f / 1000.0f);
                return;
            default:
                ((gja) zr7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
