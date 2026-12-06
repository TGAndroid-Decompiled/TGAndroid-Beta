package defpackage;

import android.app.NotificationChannel;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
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
public final class ts7 implements td, wf3, ota, pta, g28, xr5, sw7, qm0, by7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public ts7(byte b) {
        this.a = b;
    }

    public static NotificationChannel b(Object obj) {
        return (NotificationChannel) obj;
    }

    public static BlendMode e() {
        return BlendMode.SOFT_LIGHT;
    }

    public static Font f(Object obj) {
        return (Font) obj;
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 16:
                return ul.p1("fonts/rmedium.ttf");
            case 17:
                return ul.p1("fonts/rmediumitalic.ttf");
            case 18:
                return Typeface.create("serif", 1);
            case 19:
                return ul.p1("fonts/rcondensedbold.ttf");
            case 20:
                return ul.p1("fonts/rmono.ttf");
            default:
                return ul.p1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void c(Object obj, float f) {
        x08 x08Var = (x08) obj;
        switch (this.a) {
            case 10:
                x08Var.f = f;
                if (!x08Var.E || x08Var.G) {
                    x08Var.c.setStrokeWidth(ul.T1(x08Var.w, x08Var.x, f));
                    x08Var.f();
                }
                x08Var.invalidate();
                return;
            case 11:
            default:
                x08Var.s = f;
                x08Var.f();
                return;
            case 12:
                x08Var.n = f;
                if (!x08Var.E || x08Var.G) {
                    x08Var.f();
                }
                x08Var.invalidate();
                return;
        }
    }

    @Override
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override
    public final String d(int i) {
        if (i == 0) {
            return fg6.M0(2131753784, null);
        }
        if (i == 1) {
            return fg6.a0("AutoLockInTime", null, 2131753783, fg6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return fg6.a0("AutoLockInTime", null, 2131753783, fg6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return fg6.a0("AutoLockInTime", null, 2131753783, fg6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return fg6.a0("AutoLockInTime", null, 2131753783, fg6.G(5, "Hours", new Object[0]));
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
                PeerConnectionFactory.lambda$dispose$12(j);
                return;
        }
    }

    @Override
    public final float get(Object obj) {
        x08 x08Var = (x08) obj;
        switch (this.a) {
            case 9:
                return x08Var.f;
            case 10:
            default:
                return x08Var.s;
            case 11:
                return x08Var.n;
        }
    }

    @Override
    public final int l(nvb nvbVar, boolean z) {
        Bitmap bitmap = h69.a;
        return (((int) ez6.d(xpd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 6:
                wdVar.dismiss();
                return;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new wyc());
                    return;
                }
                return;
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        return zad.b;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        d99 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final void g(v39 v39Var) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }
}
