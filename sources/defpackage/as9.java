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
public final class as9 implements th8 {
    public final wh8 a = rc3.b().k(this);
    public xh8 b;

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final boolean F(boolean z, float f, u2a u2aVar) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void I(Rect rect) {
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
    public final int R() {
        return 1;
    }

    @Override
    public final int T() {
        return 1;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final nj8 Z() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final void b() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            MediaController.z().U(a77Var, true);
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void e0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            jjc jjcVar = z.F0;
            if (jjcVar != null) {
                jjcVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override
    public final void g(long j) {
        a77 a77Var = MediaController.z().v0;
        long duration = getDuration();
        if (a77Var != null && duration > 0) {
            MediaController.z().k0(a77Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final long getDuration() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            return (long) (a77Var.L0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final boolean i() {
        if (MediaController.z().v0 != null && !MediaController.z().G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            MediaController.z().V(a77Var);
        }
    }

    @Override
    public final long k() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            return (long) (a77Var.L0() * a77Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final int o0() {
        return 1;
    }

    @Override
    public final float p0() {
        return 0.0f;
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
    public final boolean v() {
        TLRPC.Message message;
        a77 a77Var = MediaController.z().v0;
        if (a77Var == null) {
            return false;
        }
        if (!a77Var.f4() && ((message = a77Var.k) == null || !message.noforwards)) {
            long B0 = a77.B0(message);
            if (!ig3.B(B0) && !ef7.s1(a77Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void B0(int i) {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void M(View view) {
    }

    @Override
    public final void Q(xh8 xh8Var) {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void m0(View view) {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
