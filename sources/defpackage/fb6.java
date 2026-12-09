package defpackage;

import java.util.ArrayList;
public final class fb6 implements bk, vd, jva {
    public final byte a;
    public final pb6 b;

    public fb6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        pb6 pb6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = pb6Var.P;
                if (i < arrayList.size()) {
                    pb6Var.x.setText(kh6.s(pb6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                pb6Var.x.setText("");
                return;
            default:
                pb6Var.G.clearFocus();
                pb6Var.O = true;
                ArrayList arrayList2 = pb6Var.R;
                int size = arrayList2.size();
                kb6 kb6Var = pb6Var.G;
                if (i < size) {
                    kb6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    kb6Var.setText("");
                }
                pb6Var.O = false;
                return;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        pb6 pb6Var = this.b;
        pb6Var.T.a(pb6Var.e);
        pb6Var.finishFragment();
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
