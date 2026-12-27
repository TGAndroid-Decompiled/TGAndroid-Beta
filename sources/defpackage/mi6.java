package defpackage;

import java.util.ArrayList;
public final class mi6 implements bl, ve, d6b {
    public final byte a;
    public final wi6 b;

    public mi6(wi6 wi6Var, byte b) {
        this.a = b;
        this.b = wi6Var;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        this.b.i0(i);
    }

    @Override
    public final void m(int i) {
        byte b = this.a;
        wi6 wi6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = wi6Var.S;
                if (i < arrayList.size()) {
                    wi6Var.x.setText(qo6.s(wi6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                wi6Var.x.setText("");
                return;
            default:
                wi6Var.J.clearFocus();
                wi6Var.R = true;
                ArrayList arrayList2 = wi6Var.U;
                int size = arrayList2.size();
                ri6 ri6Var = wi6Var.J;
                if (i < size) {
                    ri6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    ri6Var.setText("");
                }
                wi6Var.R = false;
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        wi6 wi6Var = this.b;
        wi6Var.W.a(wi6Var.e);
        wi6Var.finishFragment();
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
