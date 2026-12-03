package defpackage;

import java.util.ArrayList;
public final class i96 implements oj, md, qsa {
    public final byte a;
    public final s96 b;

    public i96(s96 s96Var, byte b) {
        this.a = b;
        this.b = s96Var;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        s96 s96Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = s96Var.P;
                if (i < arrayList.size()) {
                    s96Var.x.setText(of6.s(s96Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                s96Var.x.setText("");
                return;
            default:
                s96Var.G.clearFocus();
                s96Var.O = true;
                ArrayList arrayList2 = s96Var.R;
                int size = arrayList2.size();
                n96 n96Var = s96Var.G;
                if (i < size) {
                    n96Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    n96Var.setText("");
                }
                s96Var.O = false;
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        s96 s96Var = this.b;
        s96Var.T.a(s96Var.e);
        s96Var.finishFragment();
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
