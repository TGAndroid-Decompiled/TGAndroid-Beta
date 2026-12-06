package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class pz0 extends be9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public pz0(z32 z32Var, Context context) {
        this.c = (byte) 1;
        this.f = z32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(ke9 ke9Var) {
        switch (this.c) {
            case 0:
                ((be9) this.e).B(new oz0(this, ke9Var));
                return;
            default:
                super.B(ke9Var);
                return;
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                return ((be9) this.e).D(ef9Var);
            default:
                if (ef9Var.f == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((be9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                rz0 rz0Var = (rz0) this.f;
                if (rz0Var.F1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((be9) this.e).d(i - (!rz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                rz0 rz0Var = (rz0) callback;
                if (rz0Var.F1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((be9) obj).t(ef9Var, i - (!rz0Var.F1 ? 1 : 0));
                    return;
                }
                return;
            default:
                n3d n3dVar = (n3d) ef9Var.a;
                n3dVar.d(1, false, false);
                n3dVar.setSize(((z32) callback).K);
                n3dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new ef9(new vb((rz0) this.f, context));
                }
                return ((be9) this.e).x(viewGroup, i);
            default:
                y32 y32Var = new y32(this, context);
                y32Var.b = false;
                return new ef9(y32Var);
        }
    }

    public pz0(rz0 rz0Var, be9 be9Var, Context context) {
        this.c = (byte) 0;
        this.f = rz0Var;
        this.e = be9Var;
        this.d = context;
    }
}
