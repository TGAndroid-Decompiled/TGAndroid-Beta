package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class lz0 extends t99 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public lz0(n32 n32Var, Context context) {
        this.c = (byte) 1;
        this.f = n32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(ca9 ca9Var) {
        switch (this.c) {
            case 0:
                ((t99) this.e).B(new kz0(this, ca9Var));
                return;
            default:
                super.B(ca9Var);
                return;
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        switch (this.c) {
            case 0:
                return ((t99) this.e).D(xa9Var);
            default:
                if (xa9Var.f == 0) {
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
                return ((t99) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                nz0 nz0Var = (nz0) this.f;
                if (nz0Var.J1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((t99) this.e).d(i - (!nz0Var.J1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                nz0 nz0Var = (nz0) callback;
                if (nz0Var.J1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((t99) obj).t(xa9Var, i - (!nz0Var.J1 ? 1 : 0));
                    return;
                }
                return;
            default:
                jyc jycVar = (jyc) xa9Var.a;
                jycVar.d(1, false, false);
                jycVar.setSize(((n32) callback).r);
                jycVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new xa9(new tb((nz0) this.f, context));
                }
                return ((t99) this.e).x(viewGroup, i);
            default:
                m32 m32Var = new m32(this, context);
                m32Var.b = false;
                return new xa9(m32Var);
        }
    }

    public lz0(nz0 nz0Var, t99 t99Var, Context context) {
        this.c = (byte) 0;
        this.f = nz0Var;
        this.e = t99Var;
        this.d = context;
    }
}
