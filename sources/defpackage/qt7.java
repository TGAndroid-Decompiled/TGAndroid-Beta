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
public final class qt7 implements md, qf3, ora, pra, r08, hr5, av7, km0, kw7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, fx4 {
    public final byte a;

    public qt7(byte b) {
        this.a = b;
    }

    public static Font f(Object obj) {
        return (Font) obj;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        k79 y;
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
    public final void b(Object obj, dx4 dx4Var, int[] iArr) {
        ArrayList arrayList;
        vc8 vc8Var = (vc8) obj;
        qp qpVar = vc8Var.e;
        if (!qpVar.q(dx4Var, new rc8(vc8Var, (byte) 1)) && vc8Var.d != null) {
            return;
        }
        byte b = vc8Var.E;
        if (b != 1 && b != 2 && b != 10 && vc8Var.F) {
            arrayList = (ArrayList) qpVar.d;
        } else {
            arrayList = (ArrayList) qpVar.e;
        }
        vc8Var.d = arrayList;
        FrameLayout frameLayout = vc8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        lc9 lc9Var = vc8Var.r;
        if (lc9Var != null && lc9Var.getEmptyView() == null) {
            vc8Var.r.setEmptyView(vc8Var.x);
        }
        p30 p30Var = vc8Var.s;
        if (p30Var != null) {
            p30Var.f();
        }
        vc8Var.h = false;
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return of6.M0(2131753784, null);
        }
        if (i == 1) {
            return of6.a0("AutoLockInTime", null, 2131753783, of6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return of6.a0("AutoLockInTime", null, 2131753783, of6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return of6.a0("AutoLockInTime", null, 2131753783, of6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return of6.a0("AutoLockInTime", null, 2131753783, of6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void d(Object obj, float f) {
        hz7 hz7Var = (hz7) obj;
        switch (this.a) {
            case 5:
                hz7Var.f = f;
                if (!hz7Var.E || hz7Var.G) {
                    hz7Var.c.setStrokeWidth(ol.S1(hz7Var.w, hz7Var.x, f));
                    hz7Var.f();
                }
                hz7Var.invalidate();
                return;
            case 6:
            default:
                hz7Var.s = f;
                hz7Var.f();
                return;
            case 7:
                hz7Var.n = f;
                if (!hz7Var.E || hz7Var.G) {
                    hz7Var.f();
                }
                hz7Var.invalidate();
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
        hz7 hz7Var = (hz7) obj;
        switch (this.a) {
            case 4:
                return hz7Var.f;
            case 5:
            default:
                return hz7Var.s;
            case 6:
                return hz7Var.n;
        }
    }

    @Override
    public final int l(rtb rtbVar, boolean z) {
        Bitmap bitmap = n49.a;
        return (((int) my6.d(dod.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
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
                    S.presentFragment(new xwc());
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
    public final d9d p0(View view, d9d d9dVar) {
        return d9d.b;
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.e(j);
    }

    @Override
    public final void i(e29 e29Var) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
