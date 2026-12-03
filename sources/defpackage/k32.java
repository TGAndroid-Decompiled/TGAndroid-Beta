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
public final class k32 implements ora, pra, vx4, uw4, md, jic, e93, oic, ks2 {
    public final byte a;

    public k32(byte b) {
        this.a = b;
    }

    public static tl2 a() {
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
                    return new tl2(new PrismaHighlighter(byteArray));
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
    public final boolean c(ks6 ks6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.L1.containsValue(ks6Var);
        }
    }

    @Override
    public final g93 createDataSource() {
        return new wx(a.b);
    }

    @Override
    public final void d(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((l32) obj).setLoadProgress(f);
                return;
            case 3:
                ((q32) obj).setSwipeOffsetY(f);
                return;
            case 18:
                em2 em2Var = (em2) obj;
                em2Var.N1 = f;
                if (em2Var.getParent() != null) {
                    ((View) em2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 20:
                em2 em2Var2 = (em2) obj;
                em2Var2.O1 = f;
                if (em2Var2.getParent() != null) {
                    ((View) em2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 22:
                em2 em2Var3 = (em2) obj;
                em2Var3.P1 = f;
                if (em2Var3.getParent() != null) {
                    ((View) em2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                em2 em2Var4 = (em2) obj;
                em2Var4.Q1 = f;
                if (em2Var4.getParent() != null) {
                    ((View) em2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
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
            return of6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((l32) obj).c;
            case 2:
                return ((q32) obj).getSwipeOffsetY();
            case 17:
                return ((em2) obj).N1;
            case 19:
                return ((em2) obj).O1;
            case 21:
                return ((em2) obj).P1;
            default:
                return ((em2) obj).Q1;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 4:
                qra qraVar = q32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 6:
                pdVar.dismiss();
                return;
            default:
                pdVar.dismiss();
                return;
        }
    }
}
