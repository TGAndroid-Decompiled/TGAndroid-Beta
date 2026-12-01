package defpackage;

import android.view.View;
public final class bia implements yt3 {
    public final byte a;
    public final int[] b;
    public final kr7 c;
    public final View d;

    public bia(kr7 kr7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = kr7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                ((jja) kr7Var).F0((mja) view, iArr, f / 1000.0f);
                return;
            default:
                ((ria) kr7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
