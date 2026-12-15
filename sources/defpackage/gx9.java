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
public final class gx9 implements dn8 {
    public final gn8 a = bf3.c().k(this);
    public hn8 b;

    @Override
    public final boolean C2() {
        return false;
    }

    @Override
    public final View E0() {
        return null;
    }

    @Override
    public final boolean F() {
        TLRPC.Message message;
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var == null) {
            return false;
        }
        if (!ab7Var.h4() && ((message = ab7Var.k) == null || !message.noforwards)) {
            long B0 = ab7.B0(message);
            if (!si3.B(B0) && !lj7.s1(ab7Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final int L0() {
        return 1;
    }

    @Override
    public final int R1() {
        return 1;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final boolean T(boolean z, float f, a8a a8aVar) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        return 1;
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    public final void a() {
        this.a.b();
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final void f() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            MediaController.y().P(ab7Var, true);
        }
    }

    @Override
    public final void g(long j) {
        ab7 ab7Var = MediaController.y().v0;
        long duration = getDuration();
        if (ab7Var != null && duration > 0) {
            MediaController.y().f0(ab7Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final boolean g1() {
        return false;
    }

    @Override
    public final long getDuration() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            return (long) (ab7Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final boolean k() {
        if (MediaController.y().v0 != null && !MediaController.y().G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void l() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            MediaController.y().Q(ab7Var);
        }
    }

    @Override
    public final xo8 m1() {
        return null;
    }

    @Override
    public final long n() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            return (long) (ab7Var.M0() * ab7Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View r0(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean r1() {
        return false;
    }

    @Override
    public final int v() {
        return 0;
    }

    @Override
    public final void v1() {
        this.b = null;
        MediaController y = MediaController.y();
        boolean z = this.a.f;
        if (y.I0 == this) {
            y.I0 = null;
            tpc tpcVar = y.F0;
            if (tpcVar != null) {
                tpcVar.z0(null);
            }
            if (z) {
                y.l(true, true, false, false);
            }
        }
    }

    @Override
    public final boolean v2() {
        return false;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void A0(View view) {
    }

    @Override
    public final void D2(int i) {
    }

    @Override
    public final void K0(hn8 hn8Var) {
    }

    @Override
    public final void K1(View view) {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void W0(float f) {
    }

    @Override
    public final void o(View view) {
    }

    @Override
    public final void s0(View view) {
    }

    @Override
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
