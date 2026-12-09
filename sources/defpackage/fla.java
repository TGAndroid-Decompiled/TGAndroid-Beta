package defpackage;

import android.view.View;
public final class fla implements cv3 {
    public final byte a;
    public final int[] b;
    public final zu7 c;
    public final View d;

    public fla(zu7 zu7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                ((nma) zu7Var).F0((qma) view, iArr, f / 1000.0f);
                return;
            default:
                ((ula) zu7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
