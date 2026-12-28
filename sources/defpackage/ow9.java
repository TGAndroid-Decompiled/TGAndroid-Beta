package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ow9 implements um8 {
    public final xm8 a = we3.b().h(this);
    public ym8 b;
    public yw9 c;

    @Override
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View C(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean E() {
        xx9 xx9Var;
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && xa7Var.t4() && xa7Var.I0() != null) {
            xx9Var = xa7Var.W1(wx9.a(xa7Var.I0().id));
        } else {
            xx9Var = null;
        }
        if (xx9Var != null && MediaController.x().A(xa7Var) <= xx9Var.e + 100) {
            return true;
        }
        return false;
    }

    @Override
    public final View G() {
        return null;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final int J() {
        return 1;
    }

    @Override
    public final int L() {
        return 1;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final po8 S() {
        return null;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void U() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            ccf ccfVar = x.I0;
            if (ccfVar != null) {
                ccfVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override
    public final int Z() {
        return 1;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final yw9 a0() {
        xx9 xx9Var;
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && xa7Var.t4() && xa7Var.I0() != null) {
            xx9Var = xa7Var.W1(wx9.a(xa7Var.I0().id));
        } else {
            xx9Var = null;
        }
        if (xx9Var == null) {
            return null;
        }
        yw9 yw9Var = this.c;
        if (yw9Var == null) {
            yw9Var = new yw9();
            this.c = yw9Var;
        }
        yw9Var.f(xx9Var, Math.max(0L, MediaController.x().A(xa7Var)));
        return this.c;
    }

    @Override
    public final void b() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            MediaController.x().P(xa7Var, true);
        }
    }

    @Override
    public final float b0() {
        return 0.0f;
    }

    @Override
    public final void d(long j) {
        xa7 xa7Var = MediaController.x().y0;
        long duration = getDuration();
        if (xa7Var != null && duration > 0) {
            MediaController.x().f0(xa7Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final boolean g() {
        if (MediaController.x().y0 != null && !MediaController.x().G()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            return (long) (xa7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void i() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            MediaController.x().Q(xa7Var);
        }
    }

    @Override
    public final boolean i0() {
        TLRPC.Document I0;
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && (I0 = xa7Var.I0()) != null && xa7Var.W1(wx9.a(I0.id)) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j0() {
        return false;
    }

    @Override
    public final long k() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            return (long) (xa7Var.P0() * xa7Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        TLRPC.Message message;
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var == null) {
            return false;
        }
        if (!xa7Var.s4() && ((message = xa7Var.k) == null || !message.noforwards)) {
            long E0 = xa7.E0(message);
            if (!fj3.B(E0) && !gj7.w1(xa7Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean x(boolean z, float f, j7a j7aVar) {
        return false;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void K() {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void D(View view) {
    }

    @Override
    public final void F(View view) {
    }

    @Override
    public final void I(ym8 ym8Var) {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void X(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void l0(int i) {
    }

    @Override
    public final void d0(int i, ArrayList arrayList) {
    }

    @Override
    public final void h0(Canvas canvas, int i, int i2) {
    }
}
