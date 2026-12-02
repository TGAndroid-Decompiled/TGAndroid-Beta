package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class jz0 extends lc9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public jz0(u32 u32Var, Context context) {
        this.c = (byte) 1;
        this.f = u32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(uc9 uc9Var) {
        switch (this.c) {
            case 0:
                ((lc9) this.e).B(new iz0(this, uc9Var));
                return;
            default:
                super.B(uc9Var);
                return;
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                return ((lc9) this.e).D(pd9Var);
            default:
                if (pd9Var.f == 0) {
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
                return ((lc9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                lz0 lz0Var = (lz0) this.f;
                if (lz0Var.F1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((lc9) this.e).d(i - (!lz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                lz0 lz0Var = (lz0) callback;
                if (lz0Var.F1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((lc9) obj).t(pd9Var, i - (!lz0Var.F1 ? 1 : 0));
                    return;
                }
                return;
            default:
                q1d q1dVar = (q1d) pd9Var.a;
                q1dVar.d(1, false, false);
                q1dVar.setSize(((u32) callback).K);
                q1dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new pd9(new tb((lz0) this.f, context));
                }
                return ((lc9) this.e).x(viewGroup, i);
            default:
                t32 t32Var = new t32(this, context);
                t32Var.b = false;
                return new pd9(t32Var);
        }
    }

    public jz0(lz0 lz0Var, lc9 lc9Var, Context context) {
        this.c = (byte) 0;
        this.f = lz0Var;
        this.e = lc9Var;
        this.d = context;
    }
}
