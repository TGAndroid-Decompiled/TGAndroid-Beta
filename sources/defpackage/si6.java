package defpackage;

import java.util.ArrayList;
public final class si6 implements cl, we, k6b {
    public final byte a;
    public final cj6 b;

    public si6(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        this.b.h0(i);
    }

    @Override
    public final void j(int i) {
        byte b = this.a;
        cj6 cj6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = cj6Var.S;
                if (i < arrayList.size()) {
                    cj6Var.x.setText(xo6.s(cj6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                cj6Var.x.setText("");
                return;
            default:
                cj6Var.J.clearFocus();
                cj6Var.R = true;
                ArrayList arrayList2 = cj6Var.U;
                int size = arrayList2.size();
                xi6 xi6Var = cj6Var.J;
                if (i < size) {
                    xi6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    xi6Var.setText("");
                }
                cj6Var.R = false;
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    @Override
    public final void y(ef efVar, int i) {
        cj6 cj6Var = this.b;
        cj6Var.W.a(cj6Var.e);
        cj6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
