package defpackage;

import android.view.View;
public final class cwa implements mz3 {
    public final byte a;
    public final int[] b;
    public final f38 c;
    public final View d;

    public cwa(f38 f38Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = f38Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                ((jxa) f38Var).G0((mxa) view, iArr, f / 1000.0f);
                return;
            default:
                ((rwa) f38Var).d.G0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
