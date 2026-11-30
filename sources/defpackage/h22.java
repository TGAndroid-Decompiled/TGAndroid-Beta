package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;
public final class h22 implements loa, moa, kv4, ed, afc, o73, ffc, dr2 {
    public final byte a;

    public h22(byte b) {
        this.a = b;
    }

    public static mk2 a() {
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
                    return new mk2(new PrismaHighlighter(byteArray));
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

    public static void d(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((i22) obj).setLoadProgress(f);
                return;
            case 3:
                ((n22) obj).setSwipeOffsetY(f);
                return;
            case 16:
                xk2 xk2Var = (xk2) obj;
                xk2Var.N1 = f;
                if (xk2Var.getParent() != null) {
                    ((View) xk2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 18:
                xk2 xk2Var2 = (xk2) obj;
                xk2Var2.O1 = f;
                if (xk2Var2.getParent() != null) {
                    ((View) xk2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 20:
                xk2 xk2Var3 = (xk2) obj;
                xk2Var3.P1 = f;
                if (xk2Var3.getParent() != null) {
                    ((View) xk2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                xk2 xk2Var4 = (xk2) obj;
                xk2Var4.Q1 = f;
                if (xk2Var4.getParent() != null) {
                    ((View) xk2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final q73 createDataSource() {
        return new kx(a.b);
    }

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final List f(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((i22) obj).c;
            case 2:
                return ((n22) obj).getSwipeOffsetY();
            case 15:
                return ((xk2) obj).N1;
            case 17:
                return ((xk2) obj).O1;
            case 19:
                return ((xk2) obj).P1;
            default:
                return ((xk2) obj).Q1;
        }
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return sc6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 4:
                noa noaVar = n22.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 5:
                hdVar.dismiss();
                return;
            case 6:
            default:
                hdVar.dismiss();
                return;
            case 7:
                hdVar.dismiss();
                return;
        }
    }
}
