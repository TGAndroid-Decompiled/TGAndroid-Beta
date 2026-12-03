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
public final class l32 implements pra, qra, xx4, ww4, nd, kic, f93, pic, ls2 {
    public final byte a;

    public l32(byte b) {
        this.a = b;
    }

    public static ul2 a() {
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
                    return new ul2(new PrismaHighlighter(byteArray));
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

    public static void h(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final boolean c(ms6 ms6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.L1.containsValue(ms6Var);
        }
    }

    @Override
    public final h93 createDataSource() {
        return new xx(a.b);
    }

    @Override
    public final void d(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((m32) obj).setLoadProgress(f);
                return;
            case 3:
                ((r32) obj).setSwipeOffsetY(f);
                return;
            case 18:
                fm2 fm2Var = (fm2) obj;
                fm2Var.N1 = f;
                if (fm2Var.getParent() != null) {
                    ((View) fm2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 20:
                fm2 fm2Var2 = (fm2) obj;
                fm2Var2.O1 = f;
                if (fm2Var2.getParent() != null) {
                    ((View) fm2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 22:
                fm2 fm2Var3 = (fm2) obj;
                fm2Var3.P1 = f;
                if (fm2Var3.getParent() != null) {
                    ((View) fm2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                fm2 fm2Var4 = (fm2) obj;
                fm2Var4.Q1 = f;
                if (fm2Var4.getParent() != null) {
                    ((View) fm2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final List f(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return qf6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((m32) obj).c;
            case 2:
                return ((r32) obj).getSwipeOffsetY();
            case 17:
                return ((fm2) obj).N1;
            case 19:
                return ((fm2) obj).O1;
            case 21:
                return ((fm2) obj).P1;
            default:
                return ((fm2) obj).Q1;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 4:
                rra rraVar = r32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 6:
                qdVar.dismiss();
                return;
            default:
                qdVar.dismiss();
                return;
        }
    }
}
