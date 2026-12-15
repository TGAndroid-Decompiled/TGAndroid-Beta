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
public final class p32 implements rva, sva, ez4, ey4, vd, tmc, aa3, ymc, ft2 {
    public final byte a;

    public p32(byte b) {
        this.a = b;
    }

    public static om2 a() {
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
                    return new om2(new PrismaHighlighter(byteArray));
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

    public static void g(String str, Object obj, Object obj2, Object obj3) {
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
                zm2 zm2Var = (zm2) obj;
                zm2Var.N1 = f;
                if (zm2Var.getParent() != null) {
                    ((View) zm2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 20:
                zm2 zm2Var2 = (zm2) obj;
                zm2Var2.O1 = f;
                if (zm2Var2.getParent() != null) {
                    ((View) zm2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 22:
                zm2 zm2Var3 = (zm2) obj;
                zm2Var3.P1 = f;
                if (zm2Var3.getParent() != null) {
                    ((View) zm2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                zm2 zm2Var4 = (zm2) obj;
                zm2Var4.Q1 = f;
                if (zm2Var4.getParent() != null) {
                    ((View) zm2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final ca3 createDataSource() {
        return new iy(a.b);
    }

    @Override
    public final boolean d(uu6 uu6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.Y1.containsValue(uu6Var);
        }
    }

    @Override
    public final List e(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return ii6.H(',', "Stars", num2.intValue());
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
                return ((zm2) obj).N1;
            case 19:
                return ((zm2) obj).O1;
            case 21:
                return ((zm2) obj).P1;
            default:
                return ((zm2) obj).Q1;
        }
    }

    @Override
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final Object n(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 4:
                tva tvaVar = v32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 6:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }
}
