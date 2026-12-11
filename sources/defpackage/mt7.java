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
public final class mt7 implements ud, zf3, fua, gua, a38, at5, kx7, wm0, ty7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public mt7(byte b) {
        this.a = b;
    }

    public static NotificationChannel c(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font g(Object obj) {
        return (Font) obj;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        return kbd.b;
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 16:
                return am.q1("fonts/rmedium.ttf");
            case 17:
                return am.q1("fonts/rmediumitalic.ttf");
            case 18:
                return Typeface.create("serif", 1);
            case 19:
                return am.q1("fonts/rcondensedbold.ttf");
            case 20:
                return am.q1("fonts/rmono.ttf");
            default:
                return am.q1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        z99 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final void b(Object obj, float f) {
        r18 r18Var = (r18) obj;
        switch (this.a) {
            case 10:
                r18Var.f = f;
                if (!r18Var.E || r18Var.G) {
                    r18Var.c.setStrokeWidth(am.U1(r18Var.w, r18Var.x, f));
                    r18Var.f();
                }
                r18Var.invalidate();
                return;
            case 11:
            default:
                r18Var.s = f;
                r18Var.f();
                return;
            case 12:
                r18Var.n = f;
                if (!r18Var.E || r18Var.G) {
                    r18Var.f();
                }
                r18Var.invalidate();
                return;
        }
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final String d(int i) {
        if (i == 0) {
            return jh6.M0(2131753785, null);
        }
        if (i == 1) {
            return jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 27:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.n(j);
                return;
        }
    }

    @Override
    public final float get(Object obj) {
        r18 r18Var = (r18) obj;
        switch (this.a) {
            case 9:
                return r18Var.f;
            case 10:
            default:
                return r18Var.s;
            case 11:
                return r18Var.n;
        }
    }

    @Override
    public final int m(ewb ewbVar, boolean z) {
        Bitmap bitmap = e79.a;
        return (((int) xz6.d(jqd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 6:
                ceVar.dismiss();
                return;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new hzc());
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e(v49 v49Var) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
