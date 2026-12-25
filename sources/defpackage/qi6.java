package defpackage;

import java.util.ArrayList;
public final class qi6 implements cl, we, l5b {
    public final byte a;
    public final aj6 b;

    public qi6(aj6 aj6Var, byte b) {
        this.a = b;
        this.b = aj6Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        this.b.h0(i);
    }

    @Override
    public final void j(int i) {
        byte b = this.a;
        aj6 aj6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = aj6Var.S;
                if (i < arrayList.size()) {
                    aj6Var.x.setText(uo6.s(aj6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                aj6Var.x.setText("");
                return;
            default:
                aj6Var.J.clearFocus();
                aj6Var.R = true;
                ArrayList arrayList2 = aj6Var.U;
                int size = arrayList2.size();
                vi6 vi6Var = aj6Var.J;
                if (i < size) {
                    vi6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    vi6Var.setText("");
                }
                aj6Var.R = false;
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    @Override
    public final void y(ef efVar, int i) {
        aj6 aj6Var = this.b;
        aj6Var.W.a(aj6Var.e);
        aj6Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
