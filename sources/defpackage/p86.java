package defpackage;

import java.util.ArrayList;
public final class p86 implements gj, ed, xra {
    public final byte a;
    public final z86 b;

    public p86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override
    public final void j(int i) {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = z86Var.P;
                if (i < arrayList.size()) {
                    z86Var.x.setText(ve6.s(z86Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                z86Var.x.setText("");
                return;
            default:
                z86Var.G.clearFocus();
                z86Var.O = true;
                ArrayList arrayList2 = z86Var.R;
                int size = arrayList2.size();
                u86 u86Var = z86Var.G;
                if (i < size) {
                    u86Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    u86Var.setText("");
                }
                z86Var.O = false;
                return;
        }
    }

    @Override
    public final void m() {
        byte b = this.a;
    }

    @Override
    public final void r(hd hdVar, int i) {
        z86 z86Var = this.b;
        z86Var.T.a(z86Var.e);
        z86Var.finishFragment();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        this.b.Z(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
