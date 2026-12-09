package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class uz0 extends gf9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public uz0(d42 d42Var, Context context) {
        this.c = (byte) 1;
        this.f = d42Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(of9 of9Var) {
        switch (this.c) {
            case 0:
                ((gf9) this.e).B(new tz0(this, of9Var));
                return;
            default:
                super.B(of9Var);
                return;
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                return ((gf9) this.e).D(ig9Var);
            default:
                if (ig9Var.f == 0) {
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
                return ((gf9) obj).b() + 1;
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
                return ((gf9) this.e).d(i - (!wz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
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
                    ((gf9) obj).t(ig9Var, i - (!wz0Var.F1 ? 1 : 0));
                    return;
                }
                return;
            default:
                i4d i4dVar = (i4d) ig9Var.a;
                i4dVar.d(1, false, false);
                i4dVar.setSize(((d42) callback).K);
                i4dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new ig9(new wb((wz0) this.f, context));
                }
                return ((gf9) this.e).x(viewGroup, i);
            default:
                c42 c42Var = new c42(this, context);
                c42Var.b = false;
                return new ig9(c42Var);
        }
    }

    public uz0(wz0 wz0Var, gf9 gf9Var, Context context) {
        this.c = (byte) 0;
        this.f = wz0Var;
        this.e = gf9Var;
        this.d = context;
    }
}
