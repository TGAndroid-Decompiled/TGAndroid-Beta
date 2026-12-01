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
public final class dt9 implements xi8 {
    public final aj8 a = ld3.b().h(this);
    public bj8 b;

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, w3a w3aVar) {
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
    public final rk8 Y() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final void b() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            MediaController.z().U(a87Var, true);
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void d(long j) {
        a87 a87Var = MediaController.z().v0;
        long duration = getDuration();
        if (a87Var != null && duration > 0) {
            MediaController.z().k0(a87Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final void d0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            okc okcVar = z.F0;
            if (okcVar != null) {
                okcVar.z0(null);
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
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            return (long) (a87Var.L0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void j() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            MediaController.z().V(a87Var);
        }
    }

    @Override
    public final long k() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            return (long) (a87Var.L0() * a87Var.b0 * 1000.0d);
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
        a87 a87Var = MediaController.z().v0;
        if (a87Var == null) {
            return false;
        }
        if (!a87Var.f4() && ((message = a87Var.k) == null || !message.noforwards)) {
            long B0 = a87.B0(message);
            if (!bh3.B(B0) && !fg7.s1(a87Var.K1).E2(B0)) {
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
    public final void D0(int i) {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void N(bj8 bj8Var) {
    }

    @Override
    public final void Q() {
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
    public final void m0() {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
