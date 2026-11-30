package defpackage;

import android.view.View;
public final class qfa implements at3 {
    public final byte a;
    public final int[] b;
    public final ap7 c;
    public final View d;

    public qfa(ap7 ap7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ap7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                ((xga) ap7Var).L0((aha) view, iArr, f / 1000.0f);
                return;
            default:
                ((fga) ap7Var).d.L0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
