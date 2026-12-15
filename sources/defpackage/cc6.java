package defpackage;

import java.util.ArrayList;
public final class cc6 implements bk, vd, owa {
    public final byte a;
    public final mc6 b;

    public cc6(mc6 mc6Var, byte b) {
        this.a = b;
        this.b = mc6Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        mc6 mc6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = mc6Var.P;
                if (i < arrayList.size()) {
                    mc6Var.x.setText(hi6.s(mc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                mc6Var.x.setText("");
                return;
            default:
                mc6Var.G.clearFocus();
                mc6Var.O = true;
                ArrayList arrayList2 = mc6Var.R;
                int size = arrayList2.size();
                hc6 hc6Var = mc6Var.G;
                if (i < size) {
                    hc6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    hc6Var.setText("");
                }
                mc6Var.O = false;
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        mc6 mc6Var = this.b;
        mc6Var.T.a(mc6Var.e);
        mc6Var.finishFragment();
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
