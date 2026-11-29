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
public final class d32 implements toa, uoa, fw4, fv4, fe, lfc, n83, qfc, as2 {
    public final byte a;

    public d32(byte b) {
        this.a = b;
    }

    public static kl2 c() {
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
                    return new kl2(new PrismaHighlighter(byteArray));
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

    public static void e(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void g(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final boolean a(lq6 lq6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.z1.containsValue(lq6Var);
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((e32) obj).setLoadProgress(f);
                return;
            case 3:
                ((j32) obj).setSwipeOffsetY(f);
                return;
            case 18:
                vl2 vl2Var = (vl2) obj;
                vl2Var.N1 = f;
                if (vl2Var.getParent() != null) {
                    ((View) vl2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 20:
                vl2 vl2Var2 = (vl2) obj;
                vl2Var2.O1 = f;
                if (vl2Var2.getParent() != null) {
                    ((View) vl2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 22:
                vl2 vl2Var3 = (vl2) obj;
                vl2Var3.P1 = f;
                if (vl2Var3.getParent() != null) {
                    ((View) vl2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                vl2 vl2Var4 = (vl2) obj;
                vl2Var4.Q1 = f;
                if (vl2Var4.getParent() != null) {
                    ((View) vl2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final p83 createDataSource() {
        return new ly(a.b);
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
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
                return ((e32) obj).c;
            case 2:
                return ((j32) obj).getSwipeOffsetY();
            case 17:
                return ((vl2) obj).N1;
            case 19:
                return ((vl2) obj).O1;
            case 21:
                return ((vl2) obj).P1;
            default:
                return ((vl2) obj).Q1;
        }
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return nd6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 4:
                voa voaVar = j32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 6:
                ieVar.dismiss();
                return;
            default:
                ieVar.dismiss();
                return;
        }
    }
}
