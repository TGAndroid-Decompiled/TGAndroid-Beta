package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qz0 extends ai9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public qz0(t32 t32Var, Context context) {
        this.c = (byte) 1;
        this.f = t32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(ii9 ii9Var) {
        switch (this.c) {
            case 0:
                ((ai9) this.e).B(new pz0(this, ii9Var));
                return;
            default:
                super.B(ii9Var);
                return;
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                return ((ai9) this.e).D(cj9Var);
            default:
                if (cj9Var.f == 0) {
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
                return ((ai9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                sz0 sz0Var = (sz0) this.f;
                if (sz0Var.F1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((ai9) this.e).d(i - (!sz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                sz0 sz0Var = (sz0) callback;
                if (sz0Var.F1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((ai9) obj).t(cj9Var, i - (!sz0Var.F1 ? 1 : 0));
                    return;
                }
                return;
            default:
                m9d m9dVar = (m9d) cj9Var.a;
                m9dVar.d(1, false, false);
                m9dVar.setSize(((t32) callback).K);
                m9dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new cj9(new wb((sz0) this.f, context));
                }
                return ((ai9) this.e).x(viewGroup, i);
            default:
                s32 s32Var = new s32(this, context);
                s32Var.b = false;
                return new cj9(s32Var);
        }
    }

    public qz0(sz0 sz0Var, ai9 ai9Var, Context context) {
        this.c = (byte) 0;
        this.f = sz0Var;
        this.e = ai9Var;
        this.d = context;
    }
}
