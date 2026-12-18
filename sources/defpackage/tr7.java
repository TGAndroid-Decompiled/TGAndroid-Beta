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
public final class tr7 implements tlc, yw5, CallAudioDevice.SamplesCallback, mn0, wd, aj3, o3b, p3b, xa8, uy5, o48 {
    public final byte a;

    public tr7(byte b) {
        this.a = b;
    }

    public static NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font f(Object obj) {
        return (Font) obj;
    }

    public static void h(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static void i(Object obj) {
        throw new AssertionError(obj);
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 22:
                return cm.q1("fonts/rmedium.ttf");
            case 23:
                return cm.q1("fonts/rmediumitalic.ttf");
            case 24:
                return Typeface.create("serif", 1);
            case 25:
                return cm.q1("fonts/rcondensedbold.ttf");
            case 26:
                return cm.q1("fonts/rmono.ttf");
            default:
                return cm.q1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final Object apply(Object obj) {
        yr7 yr7Var = (yr7) obj;
        yr7Var.getClass();
        rc9 rc9Var = jc9.a;
        rc9Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            rc9Var.b(yr7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final void b(Object obj, float f) {
        l98 l98Var = (l98) obj;
        switch (this.a) {
            case 16:
                l98Var.f = f;
                if (!l98Var.H || l98Var.J) {
                    l98Var.c.setStrokeWidth(cm.U1(l98Var.w, l98Var.x, f));
                    l98Var.f();
                }
                l98Var.invalidate();
                return;
            case 17:
            default:
                l98Var.s = f;
                l98Var.f();
                return;
            case 18:
                l98Var.n = f;
                if (!l98Var.H || l98Var.J) {
                    l98Var.f();
                }
                l98Var.invalidate();
                return;
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return on6.M0(2131753785, null);
        }
        if (i == 1) {
            return on6.a0("AutoLockInTime", null, 2131753784, on6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return on6.a0("AutoLockInTime", null, 2131753784, on6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return on6.a0("AutoLockInTime", null, 2131753784, on6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return on6.a0("AutoLockInTime", null, 2131753784, on6.G(5, "Hours", new Object[0]));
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
        l98 l98Var = (l98) obj;
        switch (this.a) {
            case 15:
                return l98Var.f;
            case 16:
            default:
                return l98Var.s;
            case 17:
                return l98Var.n;
        }
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        boolean e = fk6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return pfe.m(f, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.Il, f6cVar));
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 12:
                eeVar.dismiss();
                return;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new vbd());
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        bi9 x;
        if (z && !z2 && (x = imageReceiver.x()) != null) {
            x.start();
        }
    }

    @Override
    public final void g(vc9 vc9Var) {
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }
}
