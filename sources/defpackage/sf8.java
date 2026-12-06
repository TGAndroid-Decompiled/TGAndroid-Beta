package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class sf8 implements td, vj, sd9, m8 {
    public final byte a;
    public final zf8 b;

    public sf8(zf8 zf8Var, byte b) {
        this.a = b;
        this.b = zf8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        zf8 zf8Var = this.b;
        switch (b) {
            case 1:
                zf8Var.j0(i, z);
                return;
            default:
                zf8Var.j0(i, z);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        zf8 zf8Var = this.b;
        if (zf8Var.Z) {
            zf8Var.f0(view, zf8Var.K.e.get(i));
            return true;
        } else if (view instanceof se8) {
            if9 if9Var = zf8Var.W;
            boolean z = !((se8) view).b();
            zf8Var.Y = z;
            if9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        zf8 zf8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (zf8Var = this.b).n0) != null && o8Var.isShowing()) {
            zf8Var.n0.d(true);
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        zf8 zf8Var = this.b;
        yf8 yf8Var = zf8Var.u0;
        if (yf8Var != null) {
            yf8Var.e();
        } else {
            zf8Var.c0();
        }
    }
}
