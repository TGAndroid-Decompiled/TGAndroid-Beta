package defpackage;

import java.util.ArrayList;
public final class k96 implements pj, nd, rsa {
    public final byte a;
    public final u96 b;

    public k96(u96 u96Var, byte b) {
        this.a = b;
        this.b = u96Var;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        u96 u96Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = u96Var.P;
                if (i < arrayList.size()) {
                    u96Var.x.setText(qf6.s(u96Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                u96Var.x.setText("");
                return;
            default:
                u96Var.G.clearFocus();
                u96Var.O = true;
                ArrayList arrayList2 = u96Var.R;
                int size = arrayList2.size();
                p96 p96Var = u96Var.G;
                if (i < size) {
                    p96Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    p96Var.setText("");
                }
                u96Var.O = false;
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        u96 u96Var = this.b;
        u96Var.T.a(u96Var.e);
        u96Var.finishFragment();
    }

    @Override
    public final void p() {
        byte b = this.a;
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
