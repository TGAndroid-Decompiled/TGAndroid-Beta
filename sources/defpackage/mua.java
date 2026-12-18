package defpackage;

import android.view.View;
public final class mua implements ey3 {
    public final byte a;
    public final int[] b;
    public final r18 c;
    public final View d;

    public mua(r18 r18Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = r18Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                ((tva) r18Var).F0((xva) view, iArr, f / 1000.0f);
                return;
            default:
                ((bva) r18Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
