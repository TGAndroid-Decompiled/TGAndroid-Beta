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
public final class e5a implements iu8 {
    public final lu8 a = xh3.c().h(this);
    public mu8 b;
    public o5a c;

    @Override
    public final boolean A0() {
        TLRPC.Document I0;
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && (I0 = qh7Var.I0()) != null && qh7Var.V1(m6a.a(I0.id)) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean D0() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final View H(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean N() {
        n6a n6aVar;
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && qh7Var.s4() && qh7Var.I0() != null) {
            n6aVar = qh7Var.V1(m6a.a(qh7Var.I0().id));
        } else {
            n6aVar = null;
        }
        if (n6aVar != null && MediaController.x().A(qh7Var) <= n6aVar.e + 100) {
            return true;
        }
        return false;
    }

    @Override
    public final View Q() {
        return null;
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final int T() {
        return 1;
    }

    @Override
    public final int Y() {
        return 1;
    }

    @Override
    public final void a() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            MediaController.x().P(qh7Var, true);
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final void b() {
        this.a.b();
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void c(long j) {
        qh7 qh7Var = MediaController.x().y0;
        long duration = getDuration();
        if (qh7Var != null && duration > 0) {
            MediaController.x().f0(qh7Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final ew8 c0() {
        return null;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final boolean g() {
        if (MediaController.x().y0 != null && !MediaController.x().G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void g0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            a1d a1dVar = x.I0;
            if (a1dVar != null) {
                a1dVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override
    public final long getDuration() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            return (long) (qh7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void i() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            MediaController.x().Q(qh7Var);
        }
    }

    @Override
    public final long k() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            return (long) (qh7Var.P0() * qh7Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final int q0() {
        return 1;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        TLRPC.Message message;
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null) {
            return false;
        }
        if (!qh7Var.r4() && ((message = qh7Var.k) == null || !message.noforwards)) {
            long E0 = qh7.E0(message);
            if (!im3.B(E0) && !cq7.w1(qh7Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final o5a s0() {
        n6a n6aVar;
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && qh7Var.s4() && qh7Var.I0() != null) {
            n6aVar = qh7Var.V1(m6a.a(qh7Var.I0().id));
        } else {
            n6aVar = null;
        }
        if (n6aVar == null) {
            return null;
        }
        o5a o5aVar = this.c;
        if (o5aVar == null) {
            o5aVar = new o5a();
            this.c = o5aVar;
        }
        o5aVar.f(n6aVar, Math.max(0L, MediaController.x().A(qh7Var)));
        return this.c;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final boolean z(boolean z, float f, lga lgaVar) {
        return false;
    }

    @Override
    public final void W() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void F0(int i) {
    }

    @Override
    public final void I(View view) {
    }

    @Override
    public final void O(View view) {
    }

    @Override
    public final void S(mu8 mu8Var) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void j0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
