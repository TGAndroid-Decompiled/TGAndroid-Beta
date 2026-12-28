package defpackage;

import android.view.View;
public final class kla implements fw3 {
    public final byte a;
    public final int[] b;
    public final uv7 c;
    public final View d;

    public kla(uv7 uv7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = uv7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                ((rma) uv7Var).G0((uma) view, iArr, f / 1000.0f);
                return;
            default:
                ((zla) uv7Var).d.G0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
