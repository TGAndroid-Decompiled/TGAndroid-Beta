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
public final class f6a implements iv8 {
    public final lv8 a = zh3.c().h(this);
    public mv8 b;
    public p6a c;

    @Override
    public final boolean A0() {
        TLRPC.Document I0;
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && (I0 = fi7Var.I0()) != null && fi7Var.V1(m7a.a(I0.id)) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C0() {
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
        n7a n7aVar;
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && fi7Var.s4() && fi7Var.I0() != null) {
            n7aVar = fi7Var.V1(m7a.a(fi7Var.I0().id));
        } else {
            n7aVar = null;
        }
        if (n7aVar != null && MediaController.x().A(fi7Var) <= n7aVar.e + 100) {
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
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            MediaController.x().P(fi7Var, true);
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
        fi7 fi7Var = MediaController.x().y0;
        long duration = getDuration();
        if (fi7Var != null && duration > 0) {
            MediaController.x().f0(fi7Var, ((float) j) / ((float) duration));
        }
    }

    @Override
    public final ex8 c0() {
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
    public final long getDuration() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            return (long) (fi7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final void h0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            m2d m2dVar = x.I0;
            if (m2dVar != null) {
                m2dVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override
    public final void i() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            MediaController.x().Q(fi7Var);
        }
    }

    @Override
    public final long k() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            return (long) (fi7Var.P0() * fi7Var.b0 * 1000.0d);
        }
        return 0L;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final int p0() {
        return 1;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final boolean s() {
        TLRPC.Message message;
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null) {
            return false;
        }
        if (!fi7Var.r4() && ((message = fi7Var.k) == null || !message.noforwards)) {
            long E0 = fi7.E0(message);
            if (!km3.B(E0) && !pq7.v1(fi7Var.K1).H2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final p6a s0() {
        n7a n7aVar;
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && fi7Var.s4() && fi7Var.I0() != null) {
            n7aVar = fi7Var.V1(m7a.a(fi7Var.I0().id));
        } else {
            n7aVar = null;
        }
        if (n7aVar == null) {
            return null;
        }
        p6a p6aVar = this.c;
        if (p6aVar == null) {
            p6aVar = new p6a();
            this.c = p6aVar;
        }
        p6aVar.f(n7aVar, Math.max(0L, MediaController.x().A(fi7Var)));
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
    public final boolean z(boolean z, float f, lha lhaVar) {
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
    public final void S(mv8 mv8Var) {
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
