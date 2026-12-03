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
public final class tt9 implements nj8 {
    public final rj8 a = ee3.b().h(this);
    public sj8 b;

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, m4a m4aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View G(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final View M() {
        return null;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final int P() {
        return 1;
    }

    @Override
    public final int S() {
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

    public final void a() {
        this.a.b();
    }

    @Override
    public final il8 a0() {
        return null;
    }

    @Override
    public final void b() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            MediaController.y().T(s87Var, true);
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void d(long j) {
        s87 s87Var = MediaController.y().v0;
        long duration = getDuration();
        if (s87Var != null && duration > 0) {
            MediaController.y().j0(s87Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final void e0() {
        this.b = null;
        MediaController y = MediaController.y();
        boolean z = this.a.f;
        if (y.I0 == this) {
            y.I0 = null;
            llc llcVar = y.F0;
            if (llcVar != null) {
                llcVar.z0(null);
            }
            if (z) {
                y.m(true, true, false, false);
            }
        }
    }

    @Override
    public final boolean g() {
        if (MediaController.y().v0 != null && !MediaController.y().F()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            return (long) (s87Var.L0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void j() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            MediaController.y().U(s87Var);
        }
    }

    @Override
    public final long k() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            return (long) (s87Var.L0() * s87Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final int o0() {
        return 1;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final float q0() {
        return 0.0f;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean u() {
        TLRPC.Message message;
        s87 s87Var = MediaController.y().v0;
        if (s87Var == null) {
            return false;
        }
        if (!s87Var.f4() && ((message = s87Var.k) == null || !message.noforwards)) {
            long B0 = s87.B0(message);
            if (!uh3.B(B0) && !yg7.s1(s87Var.K1).D2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final void C0(int i) {
    }

    @Override
    public final void H(View view) {
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void O(sj8 sj8Var) {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T(float f) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void l0(View view) {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
