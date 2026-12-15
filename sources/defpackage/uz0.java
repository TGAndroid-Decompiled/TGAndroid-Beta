package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class uz0 extends cg9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public uz0(z32 z32Var, Context context) {
        this.c = (byte) 1;
        this.f = z32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                ((cg9) this.e).B(new tz0(this, kg9Var));
                return;
            default:
                super.B(kg9Var);
                return;
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                return ((cg9) this.e).D(eh9Var);
            default:
                if (eh9Var.f == 0) {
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
                return ((cg9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                wz0 wz0Var = (wz0) this.f;
                if (wz0Var.F1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((cg9) this.e).d(i - (!wz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) callback;
                if (wz0Var.F1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((cg9) obj).t(eh9Var, i - (!wz0Var.F1 ? 1 : 0));
                    return;
                }
                return;
            default:
                b6d b6dVar = (b6d) eh9Var.a;
                b6dVar.d(1, false, false);
                b6dVar.setSize(((z32) callback).K);
                b6dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new eh9(new wb((wz0) this.f, context));
                }
                return ((cg9) this.e).x(viewGroup, i);
            default:
                y32 y32Var = new y32(this, context);
                y32Var.b = false;
                return new eh9(y32Var);
        }
    }

    public uz0(wz0 wz0Var, cg9 cg9Var, Context context) {
        this.c = (byte) 0;
        this.f = wz0Var;
        this.e = cg9Var;
        this.d = context;
    }
}
