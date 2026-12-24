package defpackage;

import android.app.NotificationChannel;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ft7 implements xnc, fy5, CallAudioDevice.SamplesCallback, mo0, we, fk3, k5b, l5b, lc8, b06, d68 {
    public final byte a;

    public ft7(byte b) {
        this.a = b;
    }

    public static NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font f(Object obj) {
        return (Font) obj;
    }

    public static void g(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static void h(Object obj) {
        throw new AssertionError(obj);
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 22:
                return cn.r1("fonts/rmedium.ttf");
            case 23:
                return cn.r1("fonts/rmediumitalic.ttf");
            case 24:
                return Typeface.create("serif", 1);
            case 25:
                return cn.r1("fonts/rcondensedbold.ttf");
            case 26:
                return cn.r1("fonts/rmono.ttf");
            default:
                return cn.r1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final Object apply(Object obj) {
        kt7 kt7Var = (kt7) obj;
        kt7Var.getClass();
        je9 je9Var = be9.a;
        je9Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            je9Var.a(kt7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final void b(Object obj, float f) {
        ab8 ab8Var = (ab8) obj;
        switch (this.a) {
            case 16:
                ab8Var.f = f;
                if (!ab8Var.H || ab8Var.J) {
                    ab8Var.c.setStrokeWidth(cn.V1(ab8Var.w, ab8Var.x, f));
                    ab8Var.f();
                }
                ab8Var.invalidate();
                return;
            case 17:
            default:
                ab8Var.s = f;
                ab8Var.f();
                return;
            case 18:
                ab8Var.n = f;
                if (!ab8Var.H || ab8Var.J) {
                    ab8Var.f();
                }
                ab8Var.invalidate();
                return;
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return xo6.M0(2131753753, null);
        }
        if (i == 1) {
            return xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 != 67 || i3 != 79 || i4 != 77 || (i5 != 77 && i != 2)) {
            if (i2 == 77 && i3 == 76 && i4 == 76) {
                if (i5 == 84 || i == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final float get(Object obj) {
        ab8 ab8Var = (ab8) obj;
        switch (this.a) {
            case 15:
                return ab8Var.f;
            case 16:
            default:
                return ab8Var.s;
            case 17:
                return ab8Var.n;
        }
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        boolean e = ol6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return fie.n(f, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.Il, h8cVar));
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vj9 x;
        if (z && !z2 && (x = imageReceiver.x()) != null) {
            x.start();
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 12:
                efVar.dismiss();
                return;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new ied());
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(ne9 ne9Var) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
