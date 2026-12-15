package defpackage;

import java.util.ArrayList;
public final class fc6 implements bk, vd, rwa {
    public final byte a;
    public final pc6 b;

    public fc6(pc6 pc6Var, byte b) {
        this.a = b;
        this.b = pc6Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        pc6 pc6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = pc6Var.P;
                if (i < arrayList.size()) {
                    pc6Var.x.setText(ki6.s(pc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                pc6Var.x.setText("");
                return;
            default:
                pc6Var.G.clearFocus();
                pc6Var.O = true;
                ArrayList arrayList2 = pc6Var.R;
                int size = arrayList2.size();
                kc6 kc6Var = pc6Var.G;
                if (i < size) {
                    kc6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    kc6Var.setText("");
                }
                pc6Var.O = false;
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        pc6 pc6Var = this.b;
        pc6Var.T.a(pc6Var.e);
        pc6Var.finishFragment();
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
