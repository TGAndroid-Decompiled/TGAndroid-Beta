package defpackage;

import android.view.View;
public final class cva implements kz3 {
    public final byte a;
    public final int[] b;
    public final r28 c;
    public final View d;

    public cva(r28 r28Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = r28Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                ((jwa) r28Var).G0((mwa) view, iArr, f / 1000.0f);
                return;
            default:
                ((rva) r28Var).d.G0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
