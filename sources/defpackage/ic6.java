package defpackage;

import java.util.ArrayList;
public final class ic6 implements ok, re, bva {
    public final byte a;
    public final sc6 b;

    public ic6(sc6 sc6Var, byte b) {
        this.a = b;
        this.b = sc6Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        this.b.i0(i);
    }

    @Override
    public final void m(int i) {
        byte b = this.a;
        sc6 sc6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = sc6Var.S;
                if (i < arrayList.size()) {
                    sc6Var.x.setText(ki6.s(sc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                sc6Var.x.setText("");
                return;
            default:
                sc6Var.J.clearFocus();
                sc6Var.R = true;
                ArrayList arrayList2 = sc6Var.U;
                int size = arrayList2.size();
                nc6 nc6Var = sc6Var.J;
                if (i < size) {
                    nc6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    nc6Var.setText("");
                }
                sc6Var.R = false;
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    @Override
    public final void u(ze zeVar, int i) {
        sc6 sc6Var = this.b;
        sc6Var.W.a(sc6Var.e);
        sc6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
