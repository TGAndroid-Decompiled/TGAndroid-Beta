package defpackage;

import java.util.ArrayList;
public final class s76 implements hj, fd, tqa {
    public final byte a;
    public final c86 b;

    public s76(c86 c86Var, byte b) {
        this.a = b;
        this.b = c86Var;
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        c86 c86Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = c86Var.P;
                if (i < arrayList.size()) {
                    c86Var.x.setText(xd6.s(c86Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                c86Var.x.setText("");
                return;
            default:
                c86Var.G.clearFocus();
                c86Var.O = true;
                ArrayList arrayList2 = c86Var.R;
                int size = arrayList2.size();
                x76 x76Var = c86Var.G;
                if (i < size) {
                    x76Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    x76Var.setText("");
                }
                c86Var.O = false;
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    @Override
    public final void u(id idVar, int i) {
        c86 c86Var = this.b;
        c86Var.T.a(c86Var.e);
        c86Var.finishFragment();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        this.b.Z(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
