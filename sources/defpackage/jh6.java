package defpackage;

import java.util.ArrayList;
public final class jh6 implements ck, wd, n4b {
    public final byte a;
    public final th6 b;

    public jh6(th6 th6Var, byte b) {
        this.a = b;
        this.b = th6Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        this.b.h0(i);
    }

    @Override
    public final void n(int i) {
        byte b = this.a;
        th6 th6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = th6Var.S;
                if (i < arrayList.size()) {
                    th6Var.x.setText(on6.s(th6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                th6Var.x.setText("");
                return;
            default:
                th6Var.J.clearFocus();
                th6Var.R = true;
                ArrayList arrayList2 = th6Var.U;
                int size = arrayList2.size();
                oh6 oh6Var = th6Var.J;
                if (i < size) {
                    oh6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    oh6Var.setText("");
                }
                th6Var.R = false;
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        th6 th6Var = this.b;
        th6Var.W.a(th6Var.e);
        th6Var.finishFragment();
    }

    @Override
    public final void q() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
