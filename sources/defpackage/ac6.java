package defpackage;

import java.util.ArrayList;
public final class ac6 implements bk, vd, lwa {
    public final byte a;
    public final kc6 b;

    public ac6(kc6 kc6Var, byte b) {
        this.a = b;
        this.b = kc6Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        kc6 kc6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = kc6Var.P;
                if (i < arrayList.size()) {
                    kc6Var.x.setText(fi6.s(kc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                kc6Var.x.setText("");
                return;
            default:
                kc6Var.G.clearFocus();
                kc6Var.O = true;
                ArrayList arrayList2 = kc6Var.R;
                int size = arrayList2.size();
                fc6 fc6Var = kc6Var.G;
                if (i < size) {
                    fc6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    fc6Var.setText("");
                }
                kc6Var.O = false;
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        kc6 kc6Var = this.b;
        kc6Var.T.a(kc6Var.e);
        kc6Var.finishFragment();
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
