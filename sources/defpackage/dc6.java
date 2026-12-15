package defpackage;

import java.util.ArrayList;
public final class dc6 implements bk, vd, pwa {
    public final byte a;
    public final nc6 b;

    public dc6(nc6 nc6Var, byte b) {
        this.a = b;
        this.b = nc6Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        nc6 nc6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = nc6Var.P;
                if (i < arrayList.size()) {
                    nc6Var.x.setText(ii6.s(nc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                nc6Var.x.setText("");
                return;
            default:
                nc6Var.G.clearFocus();
                nc6Var.O = true;
                ArrayList arrayList2 = nc6Var.R;
                int size = arrayList2.size();
                ic6 ic6Var = nc6Var.G;
                if (i < size) {
                    ic6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    ic6Var.setText("");
                }
                nc6Var.O = false;
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        nc6 nc6Var = this.b;
        nc6Var.T.a(nc6Var.e);
        nc6Var.finishFragment();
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
