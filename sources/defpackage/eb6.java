package defpackage;

import java.util.ArrayList;
public final class eb6 implements ak, ud, dva {
    public final byte a;
    public final ob6 b;

    public eb6(ob6 ob6Var, byte b) {
        this.a = b;
        this.b = ob6Var;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        ob6 ob6Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = ob6Var.P;
                if (i < arrayList.size()) {
                    ob6Var.x.setText(jh6.s(ob6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                ob6Var.x.setText("");
                return;
            default:
                ob6Var.G.clearFocus();
                ob6Var.O = true;
                ArrayList arrayList2 = ob6Var.R;
                int size = arrayList2.size();
                jb6 jb6Var = ob6Var.G;
                if (i < size) {
                    jb6Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    jb6Var.setText("");
                }
                ob6Var.O = false;
                return;
        }
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    @Override
    public final void p(ce ceVar, int i) {
        ob6 ob6Var = this.b;
        ob6Var.T.a(ob6Var.e);
        ob6Var.finishFragment();
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        this.b.b0(i);
    }

    private final void a() {
    }

    private final void b() {
    }
}
