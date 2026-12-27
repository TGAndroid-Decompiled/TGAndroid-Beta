package defpackage;

import android.view.View;
public final class uva implements gz3 {
    public final byte a;
    public final int[] b;
    public final a38 c;
    public final View d;

    public uva(a38 a38Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = a38Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                ((bxa) a38Var).G0((exa) view, iArr, f / 1000.0f);
                return;
            default:
                ((jwa) a38Var).d.G0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
