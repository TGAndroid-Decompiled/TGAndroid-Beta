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
public final class bt7 implements b7e, wx5, CallAudioDevice.SamplesCallback, io0, ve, wj3, d5b, e5b, hc8, tz5, y58 {
    public final byte a;

    public bt7(byte b) {
        this.a = b;
    }

    public static NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font h(Object obj) {
        return (Font) obj;
    }

    public static void i(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static void j(Object obj) {
        throw new AssertionError(obj);
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 22:
                return an.r1("fonts/rmedium.ttf");
            case 23:
                return an.r1("fonts/rmediumitalic.ttf");
            case 24:
                return Typeface.create("serif", 1);
            case 25:
                return an.r1("fonts/rcondensedbold.ttf");
            case 26:
                return an.r1("fonts/rmono.ttf");
            default:
                return an.r1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final Object apply(Object obj) {
        gt7 gt7Var = (gt7) obj;
        gt7Var.getClass();
        ge9 ge9Var = xd9.a;
        ge9Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ge9Var.a(gt7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final void b(Object obj, float f) {
        wa8 wa8Var = (wa8) obj;
        switch (this.a) {
            case 16:
                wa8Var.f = f;
                if (!wa8Var.H || wa8Var.J) {
                    wa8Var.c.setStrokeWidth(an.V1(wa8Var.w, wa8Var.x, f));
                    wa8Var.f();
                }
                wa8Var.invalidate();
                return;
            case 17:
            default:
                wa8Var.s = f;
                wa8Var.f();
                return;
            case 18:
                wa8Var.n = f;
                if (!wa8Var.H || wa8Var.J) {
                    wa8Var.f();
                }
                wa8Var.invalidate();
                return;
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return qo6.M0(2131753753, null);
        }
        if (i == 1) {
            return qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(5, "Hours", new Object[0]));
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
    public final int f(krd krdVar, boolean z) {
        boolean e = il6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return r1g.n(f, ord.u0(ord.X5, krdVar), ord.u0(ord.Il, krdVar));
    }

    @Override
    public final float get(Object obj) {
        wa8 wa8Var = (wa8) obj;
        switch (this.a) {
            case 15:
                return wa8Var.f;
            case 16:
            default:
                return wa8Var.s;
            case 17:
                return wa8Var.n;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 12:
                dfVar.dismiss();
                return;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new pxe());
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qj9 x;
        if (z && !z2 && (x = imageReceiver.x()) != null) {
            x.start();
        }
    }

    @Override
    public final void g(ke9 ke9Var) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }
}
