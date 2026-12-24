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
public final class ez9 implements wo8 {
    public final zo8 a = xe3.c().k(this);
    public ap8 b;

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final boolean E(boolean z, float f, y9a y9aVar) {
        return false;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final int S() {
        return 1;
    }

    @Override
    public final int X() {
        return 1;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void c() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            MediaController.y().P(fc7Var, true);
        }
    }

    @Override
    public final void d(long j) {
        fc7 fc7Var = MediaController.y().v0;
        long duration = getDuration();
        if (fc7Var != null && duration > 0) {
            MediaController.y().f0(fc7Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final qq8 d0() {
        return null;
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final void g0() {
        this.b = null;
        MediaController y = MediaController.y();
        boolean z = this.a.f;
        if (y.I0 == this) {
            y.I0 = null;
            ctc ctcVar = y.F0;
            if (ctcVar != null) {
                ctcVar.z0(null);
            }
            if (z) {
                y.l(true, true, false, false);
            }
        }
    }

    @Override
    public final long getDuration() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            return (long) (fc7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final boolean i() {
        if (MediaController.y().v0 != null && !MediaController.y().G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            MediaController.y().Q(fc7Var);
        }
    }

    @Override
    public final long k() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            return (long) (fc7Var.P0() * fc7Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final int n() {
        return 0;
    }

    @Override
    public final int n0() {
        return 1;
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean t() {
        TLRPC.Message message;
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null) {
            return false;
        }
        if (!fc7Var.p4() && ((message = fc7Var.k) == null || !message.noforwards)) {
            long E0 = fc7.E0(message);
            if (!qi3.B(E0) && !pk7.u1(fc7Var.K1).F2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean w0() {
        return false;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final void V() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void M(View view) {
    }

    @Override
    public final void R(ap8 ap8Var) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void h0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override
    public final void s0(Canvas canvas, int i, int i2) {
    }
}
