package defpackage;

import java.util.ArrayList;
public final class j76 implements hk, fe, tpa {
    public final byte a;
    public final t76 b;

    public j76(t76 t76Var, byte b) {
        this.a = b;
        this.b = t76Var;
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        t76 t76Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = t76Var.P;
                if (i < arrayList.size()) {
                    t76Var.x.setText(nd6.s(t76Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                t76Var.x.setText("");
                return;
            default:
                t76Var.G.clearFocus();
                t76Var.O = true;
                ArrayList arrayList2 = t76Var.R;
                int size = arrayList2.size();
                o76 o76Var = t76Var.G;
                if (i < size) {
                    o76Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    o76Var.setText("");
                }
                t76Var.O = false;
                return;
        }
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    @Override
    public final void v(ie ieVar, int i) {
        t76 t76Var = this.b;
        t76Var.T.a(t76Var.e);
        t76Var.finishFragment();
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
