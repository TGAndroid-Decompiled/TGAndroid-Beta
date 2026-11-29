package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
public final class pw7 implements toa, uoa, by7, jp5, js7, nm0, st7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, fe, pv4, lfc {
    public final byte a;

    public pw7(byte b) {
        this.a = b;
    }

    public static Font g(Object obj) {
        return (Font) obj;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        return t5d.b;
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 7:
                return hm.n1("fonts/rmedium.ttf");
            case 8:
                return hm.n1("fonts/rmediumitalic.ttf");
            case 9:
                return Typeface.create("serif", 1);
            case 10:
                return hm.n1("fonts/rcondensedbold.ttf");
            case 11:
                return hm.n1("fonts/rmono.ttf");
            default:
                return hm.n1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void b(Object obj, float f) {
        qw7 qw7Var = (qw7) obj;
        switch (this.a) {
            case 1:
                qw7Var.f = f;
                if (!qw7Var.E || qw7Var.G) {
                    qw7Var.c.setStrokeWidth(hm.R1(qw7Var.w, qw7Var.x, f));
                    qw7Var.f();
                }
                qw7Var.invalidate();
                return;
            case 2:
            default:
                qw7Var.s = f;
                qw7Var.f();
                return;
            case 3:
                qw7Var.n = f;
                if (!qw7Var.E || qw7Var.G) {
                    qw7Var.f();
                }
                qw7Var.invalidate();
                return;
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return nd6.M0(2131753760, null);
        }
        if (i == 1) {
            return nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void d(Object obj, nv4 nv4Var, int[] iArr) {
        ArrayList arrayList;
        fa8 fa8Var = (fa8) obj;
        eq eqVar = fa8Var.e;
        if (!eqVar.q(nv4Var, new ba8(fa8Var, (byte) 1)) && fa8Var.d != null) {
            return;
        }
        byte b = fa8Var.E;
        if (b != 1 && b != 2 && b != 10 && fa8Var.F) {
            arrayList = (ArrayList) eqVar.d;
        } else {
            arrayList = (ArrayList) eqVar.e;
        }
        fa8Var.d = arrayList;
        FrameLayout frameLayout = fa8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        u99 u99Var = fa8Var.r;
        if (u99Var != null && u99Var.getEmptyView() == null) {
            fa8Var.r.setEmptyView(fa8Var.x);
        }
        s30 s30Var = fa8Var.s;
        if (s30Var != null) {
            s30Var.f();
        }
        fa8Var.h = false;
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 18:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.n(j);
                return;
        }
    }

    @Override
    public final int e(wqb wqbVar, boolean z) {
        Bitmap bitmap = u19.a;
        return (((int) ow6.d(okd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final float get(Object obj) {
        qw7 qw7Var = (qw7) obj;
        switch (this.a) {
            case 0:
                return qw7Var.f;
            case 1:
            default:
                return qw7Var.s;
            case 2:
                return qw7Var.n;
        }
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return h2b.b1(false, nd6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return nd6.E(num2.intValue(), ',');
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.e(j);
    }

    @Override
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 22:
                ieVar.dismiss();
                return;
            case 23:
                ieVar.dismiss();
                return;
            case 24:
            default:
                ieVar.dismiss();
                return;
            case 25:
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 26:
                ieVar.dismiss();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        q49 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
