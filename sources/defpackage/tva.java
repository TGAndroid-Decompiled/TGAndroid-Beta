package defpackage;

import android.os.Build;
public final class tva implements f15, g15 {
    public final bwa a;

    @Override
    public final int g() {
        return this.a.T0();
    }

    @Override
    public final void o(int i) {
        bwa bwaVar = this.a;
        as3 as3Var = bwaVar.i2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (xyd.a(i, 4)) {
                as3Var.h(bwaVar.V0.e());
            }
            as3Var.e(bwaVar.n2, bwaVar.b.getWidth(), bwaVar.b.getHeight());
        }
    }
}
