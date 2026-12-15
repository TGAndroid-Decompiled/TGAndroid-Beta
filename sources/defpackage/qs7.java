package defpackage;

import android.app.NotificationChannel;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
public final class qs7 implements wm0, vd, mg3, rva, sva, i48, yt5, ly7, wz7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public qs7(byte b) {
        this.a = b;
    }

    public static NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font g(Object obj) {
        return (Font) obj;
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 17:
                return bm.q1("fonts/rmedium.ttf");
            case 18:
                return bm.q1("fonts/rmediumitalic.ttf");
            case 19:
                return Typeface.create("serif", 1);
            case 20:
                return bm.q1("fonts/rcondensedbold.ttf");
            case 21:
                return bm.q1("fonts/rmono.ttf");
            default:
                return bm.q1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void b(Object obj, float f) {
        y28 y28Var = (y28) obj;
        switch (this.a) {
            case 11:
                y28Var.f = f;
                if (!y28Var.E || y28Var.G) {
                    y28Var.c.setStrokeWidth(bm.U1(y28Var.w, y28Var.x, f));
                    y28Var.f();
                }
                y28Var.invalidate();
                return;
            case 12:
            default:
                y28Var.s = f;
                y28Var.f();
                return;
            case 13:
                y28Var.n = f;
                if (!y28Var.E || y28Var.G) {
                    y28Var.f();
                }
                y28Var.invalidate();
                return;
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return ii6.M0(2131753785, null);
        }
        if (i == 1) {
            return ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void dispose(long j) {
        PeerConnection.lambda$dispose$48(j);
    }

    @Override
    public final float get(Object obj) {
        y28 y28Var = (y28) obj;
        switch (this.a) {
            case 10:
                return y28Var.f;
            case 11:
            default:
                return y28Var.s;
            case 12:
                return y28Var.n;
        }
    }

    @Override
    public final int m(ayb aybVar, boolean z) {
        switch (this.a) {
            case 0:
                boolean e = ze6.e(262144);
                float f = 0.85f;
                if (z) {
                    if (!e) {
                        f = 0.76f;
                    }
                } else if (e) {
                    f = 0.9f;
                }
                return s4e.m(f, eyb.u0(eyb.X5, aybVar), eyb.u0(eyb.Il, aybVar));
            default:
                Bitmap bitmap = j89.a;
                return (((int) jo4.A(nsd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 7:
                deVar.dismiss();
                return;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new k1d());
                    return;
                }
                return;
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        return pdd.b;
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        eb9 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final void d(b69 b69Var) {
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
