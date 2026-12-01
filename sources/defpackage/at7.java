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
public final class at7 implements ed, xe3, yqa, zqa, b08, oq5, ku7, yl0, uv7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, mw4 {
    public final byte a;

    public at7(byte b) {
        this.a = b;
    }

    public static NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font h(Object obj) {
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
    public final void b(Object obj, float f) {
        ry7 ry7Var = (ry7) obj;
        switch (this.a) {
            case 6:
                ry7Var.f = f;
                if (!ry7Var.E || ry7Var.G) {
                    ry7Var.c.setStrokeWidth(gl.S1(ry7Var.w, ry7Var.x, f));
                    ry7Var.f();
                }
                ry7Var.invalidate();
                return;
            case 7:
            default:
                ry7Var.s = f;
                ry7Var.f();
                return;
            case 8:
                ry7Var.n = f;
                if (!ry7Var.E || ry7Var.G) {
                    ry7Var.f();
                }
                ry7Var.invalidate();
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        r69 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return ve6.M0(2131753784, null);
        }
        if (i == 1) {
            return ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void d(Object obj, kw4 kw4Var, int[] iArr) {
        ArrayList arrayList;
        fc8 fc8Var = (fc8) obj;
        dp dpVar = fc8Var.e;
        if (!dpVar.q(kw4Var, new bc8(fc8Var, (byte) 1)) && fc8Var.d != null) {
            return;
        }
        byte b = fc8Var.E;
        if (b != 1 && b != 2 && b != 10 && fc8Var.F) {
            arrayList = (ArrayList) dpVar.d;
        } else {
            arrayList = (ArrayList) dpVar.e;
        }
        fc8Var.d = arrayList;
        FrameLayout frameLayout = fc8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        tb9 tb9Var = fc8Var.r;
        if (tb9Var != null && tb9Var.getEmptyView() == null) {
            fc8Var.r.setEmptyView(fc8Var.x);
        }
        c30 c30Var = fc8Var.s;
        if (c30Var != null) {
            c30Var.f();
        }
        fc8Var.h = false;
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
        ry7 ry7Var = (ry7) obj;
        switch (this.a) {
            case 5:
                return ry7Var.f;
            case 6:
            default:
                return ry7Var.s;
            case 7:
                return ry7Var.n;
        }
    }

    @Override
    public final int l(ysb ysbVar, boolean z) {
        Bitmap bitmap = w39.a;
        return (((int) sw6.d(dnd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        return e8d.b;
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
                    S.presentFragment(new cwc());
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
    public final void f(n19 n19Var) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
