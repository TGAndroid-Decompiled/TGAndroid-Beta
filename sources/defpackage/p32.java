package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;
public final class p32 implements fua, gua, ny4, nx4, ud, rkc, m93, wkc, ts2 {
    public final byte a;

    public p32(byte b) {
        this.a = b;
    }

    public static cm2 a() {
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
                    return new cm2(new PrismaHighlighter(byteArray));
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

    public static void f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((q32) obj).setLoadProgress(f);
                return;
            case 3:
                ((v32) obj).setSwipeOffsetY(f);
                return;
            case 18:
                nm2 nm2Var = (nm2) obj;
                nm2Var.N1 = f;
                if (nm2Var.getParent() != null) {
                    ((View) nm2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 20:
                nm2 nm2Var2 = (nm2) obj;
                nm2Var2.O1 = f;
                if (nm2Var2.getParent() != null) {
                    ((View) nm2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 22:
                nm2 nm2Var3 = (nm2) obj;
                nm2Var3.P1 = f;
                if (nm2Var3.getParent() != null) {
                    ((View) nm2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                nm2 nm2Var4 = (nm2) obj;
                nm2Var4.Q1 = f;
                if (nm2Var4.getParent() != null) {
                    ((View) nm2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final o93 createDataSource() {
        return new hy(a.b);
    }

    @Override
    public final boolean d(vt6 vt6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.L1.containsValue(vt6Var);
        }
    }

    @Override
    public final List e(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return jh6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((q32) obj).c;
            case 2:
                return ((v32) obj).getSwipeOffsetY();
            case 17:
                return ((nm2) obj).N1;
            case 19:
                return ((nm2) obj).O1;
            case 21:
                return ((nm2) obj).P1;
            default:
                return ((nm2) obj).Q1;
        }
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 4:
                hua huaVar = v32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 6:
                ceVar.dismiss();
                return;
            default:
                ceVar.dismiss();
                return;
        }
    }
}
