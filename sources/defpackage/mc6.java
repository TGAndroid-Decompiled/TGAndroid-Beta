package defpackage;

import java.util.ArrayList;
public final class mc6 implements ok, re, wwa {
    public final byte a;
    public final wc6 b;

    public mc6(wc6 wc6Var, byte b) {
        this.a = b;
        this.b = wc6Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        this.b.i0(i);
    }

    @Override
    public final void m(int i) {
        byte b = this.a;
        wc6 wc6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = wc6Var.S;
                if (i < arrayList.size()) {
                    wc6Var.x.setText(fj6.s(wc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                wc6Var.x.setText("");
                return;
            default:
                wc6Var.J.clearFocus();
                wc6Var.R = true;
                ArrayList arrayList2 = wc6Var.U;
                int size = arrayList2.size();
                rc6 rc6Var = wc6Var.J;
                if (i < size) {
                    rc6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    rc6Var.setText("");
                }
                wc6Var.R = false;
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    @Override
    public final void u(ze zeVar, int i) {
        wc6 wc6Var = this.b;
        wc6Var.W.a(wc6Var.e);
        wc6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
