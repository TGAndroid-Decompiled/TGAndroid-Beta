package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class my0 extends qa9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public my0(r22 r22Var, Context context) {
        this.c = (byte) 1;
        this.f = r22Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(za9 za9Var) {
        switch (this.c) {
            case 0:
                ((qa9) this.e).B(new ly0(this, za9Var));
                return;
            default:
                super.B(za9Var);
                return;
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                return ((qa9) this.e).D(ub9Var);
            default:
                if (ub9Var.f == 0) {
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
                return ((qa9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                oy0 oy0Var = (oy0) this.f;
                if (oy0Var.J1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((qa9) this.e).d(i - (!oy0Var.J1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                oy0 oy0Var = (oy0) callback;
                if (oy0Var.J1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((qa9) obj).t(ub9Var, i - (!oy0Var.J1 ? 1 : 0));
                    return;
                }
                return;
            default:
                rzc rzcVar = (rzc) ub9Var.a;
                rzcVar.d(1, false, false);
                rzcVar.setSize(((r22) callback).r);
                rzcVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new ub9(new tb((oy0) this.f, context));
                }
                return ((qa9) this.e).x(viewGroup, i);
            default:
                q22 q22Var = new q22(this, context);
                q22Var.b = false;
                return new ub9(q22Var);
        }
    }

    public my0(oy0 oy0Var, qa9 qa9Var, Context context) {
        this.c = (byte) 0;
        this.f = oy0Var;
        this.e = qa9Var;
        this.d = context;
    }
}
