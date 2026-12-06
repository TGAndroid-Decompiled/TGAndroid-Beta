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
public final class kv9 implements dl8 {
    public final gl8 a = ke3.b().h(this);
    public hl8 b;

    @Override
    public final boolean A() {
        TLRPC.Message message;
        k97 k97Var = MediaController.z().v0;
        if (k97Var == null) {
            return false;
        }
        if (!k97Var.g4() && ((message = k97Var.k) == null || !message.noforwards)) {
            long B0 = k97.B0(message);
            if (!ai3.B(B0) && !qh7.s1(k97Var.K1).E2(B0)) {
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
    public final boolean J(boolean z, float f, f6a f6aVar) {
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
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            MediaController.z().U(k97Var, true);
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
        k97 k97Var = MediaController.z().v0;
        long duration = getDuration();
        if (k97Var != null && duration > 0) {
            MediaController.z().k0(k97Var, ((float) j) / ((float) duration));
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
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            return (long) (k97Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void i() {
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            MediaController.z().V(k97Var);
        }
    }

    @Override
    public final xm8 i0() {
        return null;
    }

    @Override
    public final long k() {
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            return (long) (k97Var.M0() * k97Var.b0 * 1000.0d);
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
            inc incVar = z.F0;
            if (incVar != null) {
                incVar.z0(null);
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
    public final void V(hl8 hl8Var) {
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
    public final void A0(int i, ArrayList arrayList) {
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
