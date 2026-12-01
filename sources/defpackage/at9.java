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
public final class at9 implements ui8 {
    public final yi8 a = ld3.b().h(this);
    public zi8 b;

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, t3a t3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final int O() {
        return 1;
    }

    @Override
    public final int R() {
        return 1;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final pk8 Y() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final void b() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            MediaController.z().U(z77Var, true);
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void d(long j) {
        z77 z77Var = MediaController.z().v0;
        long duration = getDuration();
        if (z77Var != null && duration > 0) {
            MediaController.z().k0(z77Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final void d0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            lkc lkcVar = z.F0;
            if (lkcVar != null) {
                lkcVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override
    public final boolean g() {
        if (MediaController.z().v0 != null && !MediaController.z().G()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            return (long) (z77Var.L0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void j() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            MediaController.z().V(z77Var);
        }
    }

    @Override
    public final long k() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            return (long) (z77Var.L0() * z77Var.b0 * 1000.0d);
        }
        return 0L;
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
    public final int p() {
        return 0;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean u() {
        TLRPC.Message message;
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null) {
            return false;
        }
        if (!z77Var.f4() && ((message = z77Var.k) == null || !message.noforwards)) {
            long B0 = z77.B0(message);
            if (!bh3.B(B0) && !fg7.s1(z77Var.K1).E2(B0)) {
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
    public final void Q() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void N(zi8 zi8Var) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void g0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
