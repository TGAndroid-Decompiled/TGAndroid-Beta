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
public final class cr9 implements ug8 {
    public final xg8 a = nd3.b().k(this);
    public yg8 b;

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final boolean F(boolean z, float f, v1a v1aVar) {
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
    public final oi8 Z() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final void b() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            MediaController.z().U(s67Var, true);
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
            mic micVar = z.F0;
            if (micVar != null) {
                micVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override
    public final void g(long j) {
        s67 s67Var = MediaController.z().v0;
        long duration = getDuration();
        if (s67Var != null && duration > 0) {
            MediaController.z().k0(s67Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final long getDuration() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            return (long) (s67Var.L0() * 1000.0d);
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
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            MediaController.z().V(s67Var);
        }
    }

    @Override
    public final long k() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            return (long) (s67Var.L0() * s67Var.b0 * 1000.0d);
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
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null) {
            return false;
        }
        if (!s67Var.f4() && ((message = s67Var.k) == null || !message.noforwards)) {
            long B0 = s67.B0(message);
            if (!fh3.B(B0) && !ye7.t1(s67Var.K1).F2(B0)) {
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
    public final void S() {
    }

    @Override
    public final void n0() {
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
    public final void Q(yg8 yg8Var) {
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
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
