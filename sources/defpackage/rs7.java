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
public final class rs7 implements pmc, by5, CallAudioDevice.SamplesCallback, lo0, we, dk3, l4b, m4b, mb8, xz5, p58 {
    public final byte a;

    public rs7(byte b) {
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
        ws7 ws7Var = (ws7) obj;
        ws7Var.getClass();
        kd9 kd9Var = bd9.a;
        kd9Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            kd9Var.a(ws7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final void b(Object obj, float f) {
        da8 da8Var = (da8) obj;
        switch (this.a) {
            case 16:
                da8Var.f = f;
                if (!da8Var.H || da8Var.J) {
                    da8Var.c.setStrokeWidth(cn.V1(da8Var.w, da8Var.x, f));
                    da8Var.f();
                }
                da8Var.invalidate();
                return;
            case 17:
            default:
                da8Var.s = f;
                da8Var.f();
                return;
            case 18:
                da8Var.n = f;
                if (!da8Var.H || da8Var.J) {
                    da8Var.f();
                }
                da8Var.invalidate();
                return;
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return uo6.M0(2131753753, null);
        }
        if (i == 1) {
            return uo6.a0("AutoLockInTime", null, 2131753752, uo6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return uo6.a0("AutoLockInTime", null, 2131753752, uo6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return uo6.a0("AutoLockInTime", null, 2131753752, uo6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return uo6.a0("AutoLockInTime", null, 2131753752, uo6.G(5, "Hours", new Object[0]));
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
        da8 da8Var = (da8) obj;
        switch (this.a) {
            case 15:
                return da8Var.f;
            case 16:
            default:
                return da8Var.s;
            case 17:
                return da8Var.n;
        }
    }

    @Override
    public final int n(z6c z6cVar, boolean z) {
        boolean e = ml6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return che.n(f, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.Il, z6cVar));
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        vi9 x;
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
                    T.presentFragment(new ycd());
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(od9 od9Var) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
