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
public final class h22 implements spa, tpa, fw4, fv4, fd, hgc, r73, mgc, er2 {
    public final byte a;

    public h22(byte b) {
        this.a = b;
    }

    public static nk2 a() {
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
                    return new nk2(new PrismaHighlighter(byteArray));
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
    public final boolean c(uq6 uq6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.z1.containsValue(uq6Var);
        }
    }

    @Override
    public final t73 createDataSource() {
        return new kx(a.b);
    }

    @Override
    public final void d(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((i22) obj).setLoadProgress(f);
                return;
            case 3:
                ((n22) obj).setSwipeOffsetY(f);
                return;
            case 18:
                yk2 yk2Var = (yk2) obj;
                yk2Var.N1 = f;
                if (yk2Var.getParent() != null) {
                    ((View) yk2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 20:
                yk2 yk2Var2 = (yk2) obj;
                yk2Var2.O1 = f;
                if (yk2Var2.getParent() != null) {
                    ((View) yk2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 22:
                yk2 yk2Var3 = (yk2) obj;
                yk2Var3.P1 = f;
                if (yk2Var3.getParent() != null) {
                    ((View) yk2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                yk2 yk2Var4 = (yk2) obj;
                yk2Var4.Q1 = f;
                if (yk2Var4.getParent() != null) {
                    ((View) yk2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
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
            return xd6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((i22) obj).c;
            case 2:
                return ((n22) obj).getSwipeOffsetY();
            case 17:
                return ((yk2) obj).N1;
            case 19:
                return ((yk2) obj).O1;
            case 21:
                return ((yk2) obj).P1;
            default:
                return ((yk2) obj).Q1;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 4:
                upa upaVar = n22.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 6:
                idVar.dismiss();
                return;
            default:
                idVar.dismiss();
                return;
        }
    }
}
