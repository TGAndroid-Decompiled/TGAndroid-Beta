package defpackage;

import java.util.ArrayList;
public final class o66 implements gj, ed, lpa {
    public final byte a;
    public final y66 b;

    public o66(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = y66Var.P;
                if (i < arrayList.size()) {
                    y66Var.x.setText(sc6.s(y66Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                y66Var.x.setText("");
                return;
            default:
                y66Var.G.clearFocus();
                y66Var.O = true;
                ArrayList arrayList2 = y66Var.R;
                int size = arrayList2.size();
                t66 t66Var = y66Var.G;
                if (i < size) {
                    t66Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    t66Var.setText("");
                }
                y66Var.O = false;
                return;
        }
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    @Override
    public final void w(hd hdVar, int i) {
        y66 y66Var = this.b;
        y66Var.T.a(y66Var.e);
        y66Var.finishFragment();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        this.b.Y(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
