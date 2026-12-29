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
public final class ay1 implements ok, mn0, fu5, wva, xva, g05, gz4, re, obf, g93 {
    public final byte a;

    public ay1(byte b) {
        this.a = b;
    }

    public static xl2 a() {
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
                    return new xl2(new PrismaHighlighter(byteArray));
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

    public static void b(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof ic9) {
            ic9 ic9Var = (ic9) s;
            ic9Var.L(0);
            ic9Var.stop();
            ic9Var.P(false, 0.0f);
        }
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((k32) obj).setLoadProgress(f);
                return;
            case 6:
                ((p32) obj).setSwipeOffsetY(f);
                return;
            case 21:
                im2 im2Var = (im2) obj;
                im2Var.Q1 = f;
                if (im2Var.getParent() != null) {
                    ((View) im2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 23:
                im2 im2Var2 = (im2) obj;
                im2Var2.R1 = f;
                if (im2Var2.getParent() != null) {
                    ((View) im2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                im2 im2Var3 = (im2) obj;
                im2Var3.S1 = f;
                if (im2Var3.getParent() != null) {
                    ((View) im2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                im2 im2Var4 = (im2) obj;
                im2Var4.T1 = f;
                if (im2Var4.getParent() != null) {
                    ((View) im2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final i93 createDataSource() {
        return new ty(a.b);
    }

    @Override
    public final boolean d(bw6 bw6Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(bw6Var);
        }
    }

    @Override
    public final int e(ule uleVar, boolean z) {
        return yle.q1(0.94f, yle.u0(yle.A8, uleVar));
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((k32) obj).c;
            case 5:
                return ((p32) obj).getSwipeOffsetY();
            case 20:
                return ((im2) obj).Q1;
            case 22:
                return ((im2) obj).R1;
            case 24:
                return ((im2) obj).S1;
            default:
                return ((im2) obj).T1;
        }
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return fj6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 7:
                yva yvaVar = p32.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 9:
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
                return;
        }
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
