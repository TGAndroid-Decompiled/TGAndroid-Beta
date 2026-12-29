package defpackage;

import android.view.View;
public final class gna implements gw3 {
    public final byte a;
    public final int[] b;
    public final ax7 c;
    public final View d;

    public gna(ax7 ax7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ax7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                ((noa) ax7Var).G0((qoa) view, iArr, f / 1000.0f);
                return;
            default:
                ((vna) ax7Var).d.G0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
