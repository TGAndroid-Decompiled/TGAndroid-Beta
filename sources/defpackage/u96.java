package defpackage;

import java.util.ArrayList;
public final class u96 implements pj, nd, dua {
    public final byte a;
    public final ea6 b;

    public u96(ea6 ea6Var, byte b) {
        this.a = b;
        this.b = ea6Var;
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        ea6 ea6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = ea6Var.P;
                if (i < arrayList.size()) {
                    ea6Var.x.setText(ag6.s(ea6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                ea6Var.x.setText("");
                return;
            default:
                ea6Var.G.clearFocus();
                ea6Var.O = true;
                ArrayList arrayList2 = ea6Var.R;
                int size = arrayList2.size();
                z96 z96Var = ea6Var.G;
                if (i < size) {
                    z96Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    z96Var.setText("");
                }
                ea6Var.O = false;
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        ea6 ea6Var = this.b;
        ea6Var.T.a(ea6Var.e);
        ea6Var.finishFragment();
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
