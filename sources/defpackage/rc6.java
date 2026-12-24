package defpackage;

import java.util.ArrayList;
public final class rc6 implements bk, vd, qya {
    public final byte a;
    public final bd6 b;

    public rc6(bd6 bd6Var, byte b) {
        this.a = b;
        this.b = bd6Var;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        this.b.a0(i);
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        bd6 bd6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = bd6Var.P;
                if (i < arrayList.size()) {
                    bd6Var.x.setText(wi6.s(bd6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                bd6Var.x.setText("");
                return;
            default:
                bd6Var.G.clearFocus();
                bd6Var.O = true;
                ArrayList arrayList2 = bd6Var.R;
                int size = arrayList2.size();
                wc6 wc6Var = bd6Var.G;
                if (i < size) {
                    wc6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    wc6Var.setText("");
                }
                bd6Var.O = false;
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    @Override
    public final void u(de deVar, int i) {
        bd6 bd6Var = this.b;
        bd6Var.T.a(bd6Var.e);
        bd6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
