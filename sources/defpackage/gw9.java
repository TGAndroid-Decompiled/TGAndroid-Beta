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
public final class gw9 implements km8 {
    public final nm8 a = pe3.b().h(this);
    public om8 b;

    @Override
    public final boolean B() {
        TLRPC.Message message;
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var == null) {
            return false;
        }
        if (!pa7Var.g4() && ((message = pa7Var.k) == null || !message.noforwards)) {
            long B0 = pa7.B0(message);
            if (!gi3.B(B0) && !xi7.s1(pa7Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean H0() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J(boolean z, float f, z6a z6aVar) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View O(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final View T() {
        return null;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int W() {
        return 1;
    }

    @Override
    public final int Z() {
        return 1;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final void b() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            MediaController.z().U(pa7Var, true);
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void f(long j) {
        pa7 pa7Var = MediaController.z().v0;
        long duration = getDuration();
        if (pa7Var != null && duration > 0) {
            MediaController.z().k0(pa7Var, ((float) j) / ((float) duration));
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
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            return (long) (pa7Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final eo8 h0() {
        return null;
    }

    @Override
    public final void i() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            MediaController.z().V(pa7Var);
        }
    }

    @Override
    public final long k() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            return (long) (pa7Var.M0() * pa7Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final void m0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            doc docVar = z.F0;
            if (docVar != null) {
                docVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final int x0() {
        return 1;
    }

    @Override
    public final float y0() {
        return 0.0f;
    }

    @Override
    public final void L0(int i) {
    }

    @Override
    public final void P(View view) {
    }

    @Override
    public final void S(View view) {
    }

    @Override
    public final void V(om8 om8Var) {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void t0(View view) {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override
    public final void D0(Canvas canvas, int i, int i2) {
    }
}
