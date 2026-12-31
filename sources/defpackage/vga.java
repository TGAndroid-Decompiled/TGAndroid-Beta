package defpackage;

import android.view.View;
public final class vga implements qu3 {
    public final byte a;
    public final int[] b;
    public final ss7 c;
    public final View d;

    public vga(ss7 ss7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                ((bia) ss7Var).F0((eia) view, iArr, f / 1000.0f);
                return;
            default:
                ((kha) ss7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
