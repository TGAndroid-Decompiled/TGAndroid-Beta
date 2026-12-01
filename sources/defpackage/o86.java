package defpackage;

import java.util.ArrayList;
public final class o86 implements gj, ed, yra {
    public final byte a;
    public final y86 b;

    public o86(y86 y86Var, byte b) {
        this.a = b;
        this.b = y86Var;
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        y86 y86Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = y86Var.P;
                if (i < arrayList.size()) {
                    y86Var.x.setText(ue6.s(y86Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                y86Var.x.setText("");
                return;
            default:
                y86Var.G.clearFocus();
                y86Var.O = true;
                ArrayList arrayList2 = y86Var.R;
                int size = arrayList2.size();
                t86 t86Var = y86Var.G;
                if (i < size) {
                    t86Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    t86Var.setText("");
                }
                y86Var.O = false;
                return;
        }
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    @Override
    public final void r(hd hdVar, int i) {
        y86 y86Var = this.b;
        y86Var.T.a(y86Var.e);
        y86Var.finishFragment();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
