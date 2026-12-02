package defpackage;

import java.util.ArrayList;
public final class j96 implements oj, md, rsa {
    public final byte a;
    public final t96 b;

    public j96(t96 t96Var, byte b) {
        this.a = b;
        this.b = t96Var;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        t96 t96Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = t96Var.P;
                if (i < arrayList.size()) {
                    t96Var.x.setText(pf6.s(t96Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                t96Var.x.setText("");
                return;
            default:
                t96Var.G.clearFocus();
                t96Var.O = true;
                ArrayList arrayList2 = t96Var.R;
                int size = arrayList2.size();
                o96 o96Var = t96Var.G;
                if (i < size) {
                    o96Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    o96Var.setText("");
                }
                t96Var.O = false;
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        t96 t96Var = this.b;
        t96Var.T.a(t96Var.e);
        t96Var.finishFragment();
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
