package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;
public final class dz1 implements ck, mn0, uy5, o3b, p3b, h35, h25, wd, svc, gb3 {
    public final byte a;

    public dz1(byte b) {
        this.a = b;
    }

    public static rn2 a() {
        InputStream open = a.b.getAssets().open("grammars.dat");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = open.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    open.close();
                    return new rn2(new PrismaHighlighter(byteArray));
                }
            }
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void c(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void e(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((r42) obj).setLoadProgress(f);
                return;
            case 6:
                ((w42) obj).setSwipeOffsetY(f);
                return;
            case 21:
                co2 co2Var = (co2) obj;
                co2Var.Q1 = f;
                if (co2Var.getParent() != null) {
                    ((View) co2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 23:
                co2 co2Var2 = (co2) obj;
                co2Var2.R1 = f;
                if (co2Var2.getParent() != null) {
                    ((View) co2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                co2 co2Var3 = (co2) obj;
                co2Var3.S1 = f;
                if (co2Var3.getParent() != null) {
                    ((View) co2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                co2 co2Var4 = (co2) obj;
                co2Var4.T1 = f;
                if (co2Var4.getParent() != null) {
                    ((View) co2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final ib3 createDataSource() {
        return new ky(a.b);
    }

    @Override
    public final boolean d(p07 p07Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(p07Var);
        }
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((r42) obj).c;
            case 5:
                return ((w42) obj).getSwipeOffsetY();
            case 20:
                return ((co2) obj).Q1;
            case 22:
                return ((co2) obj).R1;
            case 24:
                return ((co2) obj).S1;
            default:
                return ((co2) obj).T1;
        }
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return on6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final Object m(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 7:
                q3b q3bVar = w42.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        return j6c.p1(0.94f, j6c.u0(j6c.A8, f6cVar));
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 9:
                eeVar.dismiss();
                return;
            default:
                eeVar.dismiss();
                return;
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof bi9) {
            bi9 bi9Var = (bi9) s;
            bi9Var.L(0);
            bi9Var.stop();
            bi9Var.P(false, 0.0f);
        }
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }
}
