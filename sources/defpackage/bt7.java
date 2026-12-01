package defpackage;

import android.app.NotificationChannel;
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
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
public final class bt7 implements ed, xe3, zqa, ara, c08, nq5, lu7, yl0, vv7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, lw4 {
    public final byte a;

    public bt7(byte b) {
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
            case 12:
                return gl.o1("fonts/rmedium.ttf");
            case 13:
                return gl.o1("fonts/rmediumitalic.ttf");
            case 14:
                return Typeface.create("serif", 1);
            case 15:
                return gl.o1("fonts/rcondensedbold.ttf");
            case 16:
                return gl.o1("fonts/rmono.ttf");
            default:
                return gl.o1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void b(Object obj, jw4 jw4Var, int[] iArr) {
        ArrayList arrayList;
        gc8 gc8Var = (gc8) obj;
        dp dpVar = gc8Var.e;
        if (!dpVar.q(jw4Var, new cc8(gc8Var, (byte) 1)) && gc8Var.d != null) {
            return;
        }
        byte b = gc8Var.E;
        if (b != 1 && b != 2 && b != 10 && gc8Var.F) {
            arrayList = (ArrayList) dpVar.d;
        } else {
            arrayList = (ArrayList) dpVar.e;
        }
        gc8Var.d = arrayList;
        FrameLayout frameLayout = gc8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ub9 ub9Var = gc8Var.r;
        if (ub9Var != null && ub9Var.getEmptyView() == null) {
            gc8Var.r.setEmptyView(gc8Var.x);
        }
        c30 c30Var = gc8Var.s;
        if (c30Var != null) {
            c30Var.f();
        }
        gc8Var.h = false;
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        t69 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return ue6.M0(2131753784, null);
        }
        if (i == 1) {
            return ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void d(Object obj, float f) {
        sy7 sy7Var = (sy7) obj;
        switch (this.a) {
            case 6:
                sy7Var.f = f;
                if (!sy7Var.E || sy7Var.G) {
                    sy7Var.c.setStrokeWidth(gl.S1(sy7Var.w, sy7Var.x, f));
                    sy7Var.f();
                }
                sy7Var.invalidate();
                return;
            case 7:
            default:
                sy7Var.s = f;
                sy7Var.f();
                return;
            case 8:
                sy7Var.n = f;
                if (!sy7Var.E || sy7Var.G) {
                    sy7Var.f();
                }
                sy7Var.invalidate();
                return;
        }
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 23:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.n(j);
                return;
        }
    }

    @Override
    public final float get(Object obj) {
        sy7 sy7Var = (sy7) obj;
        switch (this.a) {
            case 5:
                return sy7Var.f;
            case 6:
            default:
                return sy7Var.s;
            case 7:
                return sy7Var.n;
        }
    }

    @Override
    public final int m(atb atbVar, boolean z) {
        Bitmap bitmap = x39.a;
        return (((int) rw6.d(end.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 2:
                hdVar.dismiss();
                return;
            case 3:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new dwc());
                    return;
                }
                return;
            case 27:
                hdVar.dismiss();
                return;
            default:
                hdVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.e(j);
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void i(o19 o19Var) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
