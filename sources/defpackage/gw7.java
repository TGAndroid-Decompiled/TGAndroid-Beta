package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
public final class gw7 implements moa, qx7, no5, yr7, nl0, it7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, ed, afc, lpa {
    public final byte a;

    public gw7(byte b) {
        this.a = b;
    }

    public static Font e(Object obj) {
        return (Font) obj;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        return i5d.b;
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 2:
                return gl.o1("fonts/rmedium.ttf");
            case 3:
                return gl.o1("fonts/rmediumitalic.ttf");
            case 4:
                return Typeface.create("serif", 1);
            case 5:
                return gl.o1("fonts/rcondensedbold.ttf");
            case 6:
                return gl.o1("fonts/rmono.ttf");
            default:
                return gl.o1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void b(Object obj, float f) {
        hw7 hw7Var = (hw7) obj;
        hw7Var.s = f;
        hw7Var.f();
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return sc6.M0(2131753784, null);
        }
        if (i == 1) {
            return sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 13:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.n(j);
                return;
        }
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return b2b.a1(false, sc6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return sc6.E(num2.intValue(), ',');
    }

    @Override
    public final int k(kqb kqbVar, boolean z) {
        Bitmap bitmap = m19.a;
        return (((int) uv6.d(bkd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void l(int i) {
        kha.X0 = i;
        kha.x();
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.e(j);
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        j49 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 17:
                hdVar.dismiss();
                return;
            case 18:
                hdVar.dismiss();
                return;
            case 19:
                Drawable[] drawableArr = PhotoViewer.d9;
                return;
            case 20:
                hdVar.dismiss();
                return;
            case 21:
                hdVar.dismiss();
                return;
            case 22:
            case 23:
            default:
                hdVar.dismiss();
                return;
            case 24:
                RectF rectF = ProfileActivity.Z6;
                hdVar.dismiss();
                return;
            case 25:
                hdVar.dismiss();
                return;
        }
    }

    @Override
    public final void n() {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }
}
