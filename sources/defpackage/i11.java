package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class i11 extends to9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public i11(y52 y52Var, Context context) {
        this.c = (byte) 1;
        this.f = y52Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(bp9 bp9Var) {
        switch (this.c) {
            case 0:
                ((to9) this.e).B(new h11(this, bp9Var));
                return;
            default:
                super.B(bp9Var);
                return;
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                return ((to9) this.e).D(vp9Var);
            default:
                if (vp9Var.f == 0) {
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
                return ((to9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                k11 k11Var = (k11) this.f;
                if (k11Var.I1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((to9) this.e).d(i - (!k11Var.I1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                k11 k11Var = (k11) callback;
                if (k11Var.I1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((to9) obj).t(vp9Var, i - (!k11Var.I1 ? 1 : 0));
                    return;
                }
                return;
            default:
                cjd cjdVar = (cjd) vp9Var.a;
                cjdVar.d(1, false, false);
                cjdVar.setSize(((y52) callback).N);
                cjdVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new vp9(new wb((k11) this.f, context));
                }
                return ((to9) this.e).x(viewGroup, i);
            default:
                x52 x52Var = new x52(this, context);
                x52Var.b = false;
                return new vp9(x52Var);
        }
    }

    public i11(k11 k11Var, to9 to9Var, Context context) {
        this.c = (byte) 0;
        this.f = k11Var;
        this.e = to9Var;
        this.d = context;
    }
}
