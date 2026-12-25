package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class h11 extends tn9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public h11(w52 w52Var, Context context) {
        this.c = (byte) 1;
        this.f = w52Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(bo9 bo9Var) {
        switch (this.c) {
            case 0:
                ((tn9) this.e).B(new g11(this, bo9Var));
                return;
            default:
                super.B(bo9Var);
                return;
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                return ((tn9) this.e).D(vo9Var);
            default:
                if (vo9Var.f == 0) {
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
                return ((tn9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                j11 j11Var = (j11) this.f;
                if (j11Var.I1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((tn9) this.e).d(i - (!j11Var.I1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                j11 j11Var = (j11) callback;
                if (j11Var.I1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((tn9) obj).t(vo9Var, i - (!j11Var.I1 ? 1 : 0));
                    return;
                }
                return;
            default:
                shd shdVar = (shd) vo9Var.a;
                shdVar.d(1, false, false);
                shdVar.setSize(((w52) callback).N);
                shdVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new vo9(new wb((j11) this.f, context));
                }
                return ((tn9) this.e).x(viewGroup, i);
            default:
                v52 v52Var = new v52(this, context);
                v52Var.b = false;
                return new vo9(v52Var);
        }
    }

    public h11(j11 j11Var, tn9 tn9Var, Context context) {
        this.c = (byte) 0;
        this.f = j11Var;
        this.e = tn9Var;
        this.d = context;
    }
}
