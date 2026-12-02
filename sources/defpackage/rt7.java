package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
public final class rt7 implements md, qf3, pra, qra, s08, ir5, bv7, km0, lw7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, gx4 {
    public final byte a;

    public rt7(byte b) {
        this.a = b;
    }

    public static Font f(Object obj) {
        return (Font) obj;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        l79 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 11:
                return ol.o1("fonts/rmedium.ttf");
            case 12:
                return ol.o1("fonts/rmediumitalic.ttf");
            case 13:
                return Typeface.create("serif", 1);
            case 14:
                return ol.o1("fonts/rcondensedbold.ttf");
            case 15:
                return ol.o1("fonts/rmono.ttf");
            default:
                return ol.o1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void b(Object obj, ex4 ex4Var, int[] iArr) {
        ArrayList arrayList;
        wc8 wc8Var = (wc8) obj;
        qp qpVar = wc8Var.e;
        if (!qpVar.q(ex4Var, new sc8(wc8Var, (byte) 1)) && wc8Var.d != null) {
            return;
        }
        byte b = wc8Var.E;
        if (b != 1 && b != 2 && b != 10 && wc8Var.F) {
            arrayList = (ArrayList) qpVar.d;
        } else {
            arrayList = (ArrayList) qpVar.e;
        }
        wc8Var.d = arrayList;
        FrameLayout frameLayout = wc8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        mc9 mc9Var = wc8Var.r;
        if (mc9Var != null && mc9Var.getEmptyView() == null) {
            wc8Var.r.setEmptyView(wc8Var.x);
        }
        p30 p30Var = wc8Var.s;
        if (p30Var != null) {
            p30Var.f();
        }
        wc8Var.h = false;
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return pf6.M0(2131753784, null);
        }
        if (i == 1) {
            return pf6.a0("AutoLockInTime", null, 2131753783, pf6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return pf6.a0("AutoLockInTime", null, 2131753783, pf6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return pf6.a0("AutoLockInTime", null, 2131753783, pf6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return pf6.a0("AutoLockInTime", null, 2131753783, pf6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void d(Object obj, float f) {
        iz7 iz7Var = (iz7) obj;
        switch (this.a) {
            case 5:
                iz7Var.f = f;
                if (!iz7Var.E || iz7Var.G) {
                    iz7Var.c.setStrokeWidth(ol.S1(iz7Var.w, iz7Var.x, f));
                    iz7Var.f();
                }
                iz7Var.invalidate();
                return;
            case 6:
            default:
                iz7Var.s = f;
                iz7Var.f();
                return;
            case 7:
                iz7Var.n = f;
                if (!iz7Var.E || iz7Var.G) {
                    iz7Var.f();
                }
                iz7Var.invalidate();
                return;
        }
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 22:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.n(j);
                return;
        }
    }

    @Override
    public final float get(Object obj) {
        iz7 iz7Var = (iz7) obj;
        switch (this.a) {
            case 4:
                return iz7Var.f;
            case 5:
            default:
                return iz7Var.s;
            case 6:
                return iz7Var.n;
        }
    }

    @Override
    public final int l(stb stbVar, boolean z) {
        Bitmap bitmap = o49.a;
        return (((int) ny6.d(eod.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 1:
                pdVar.dismiss();
                return;
            case 2:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ywc());
                    return;
                }
                return;
            case 26:
                pdVar.dismiss();
                return;
            case 27:
                pdVar.dismiss();
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
        }
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        return e9d.b;
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.e(j);
    }

    @Override
    public final void i(f29 f29Var) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
