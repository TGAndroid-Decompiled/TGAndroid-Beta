package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c11 extends no9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public c11(r52 r52Var, Context context) {
        this.c = (byte) 1;
        this.f = r52Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                ((no9) this.e).B(new b11(this, vo9Var));
                return;
            default:
                super.B(vo9Var);
                return;
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                return ((no9) this.e).D(pp9Var);
            default:
                if (pp9Var.f == 0) {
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
                return ((no9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                e11 e11Var = (e11) this.f;
                if (e11Var.I1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((no9) this.e).d(i - (!e11Var.I1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                e11 e11Var = (e11) callback;
                if (e11Var.I1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((no9) obj).t(pp9Var, i - (!e11Var.I1 ? 1 : 0));
                    return;
                }
                return;
            default:
                j2f j2fVar = (j2f) pp9Var.a;
                j2fVar.d(1, false, false);
                j2fVar.setSize(((r52) callback).N);
                j2fVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new pp9(new wb((e11) this.f, context));
                }
                return ((no9) this.e).x(viewGroup, i);
            default:
                q52 q52Var = new q52(this, context);
                q52Var.b = false;
                return new pp9(q52Var);
        }
    }

    public c11(e11 e11Var, no9 no9Var, Context context) {
        this.c = (byte) 0;
        this.f = e11Var;
        this.e = no9Var;
        this.d = context;
    }
}
