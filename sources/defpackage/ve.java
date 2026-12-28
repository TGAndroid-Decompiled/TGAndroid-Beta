package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class ve implements wie {
    public final byte a;
    public final Object b;

    public ve(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return aje.I.o();
            case 3:
                return ((uc8) obj).W;
            case 4:
                return ((mle) obj).f.a.a();
        }
    }

    @Override
    public final ColorFilter b() {
        byte b = this.a;
        return aje.p3;
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return aje.W0(str);
            case 3:
                return aje.W0(str);
            case 4:
                return ((mle) this.b).f.a.c(str);
        }
    }

    @Override
    public final bha d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                return aje.X;
            case 4:
                wke wkeVar = ((mle) this.b).f.a;
                if (wkeVar != null) {
                    return wkeVar.c;
                }
                return aje.X;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return fna.B0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ze) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((mle) obj).f.a.h(i);
            default:
                return ((o4f) obj).I(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((mle) this.b).f.a.g();
            default:
                return false;
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                uc8 uc8Var = (uc8) obj;
                if (str.equals("drawableMsgIn")) {
                    return uc8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return uc8Var.y;
                }
                wie wieVar = uc8Var.s;
                if (wieVar != null) {
                    return wieVar.getDrawable(str);
                }
                return aje.R0(str);
            case 4:
                ple pleVar = ((mle) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return pleVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return pleVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return pleVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return pleVar.Z;
                }
                wke wkeVar = pleVar.a;
                if (wkeVar != null) {
                    return wkeVar.getDrawable(str);
                }
                return aje.R0(str);
            default:
                return null;
        }
    }

    @Override
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ze) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yv1) obj).getThemedColor(i);
            case 3:
                uc8 uc8Var = (uc8) obj;
                SparseIntArray sparseIntArray = uc8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                wie wieVar = uc8Var.s;
                if (wieVar != null) {
                    return wieVar.h(i);
                }
                return aje.v0(null, i, false);
            case 4:
                return ((mle) obj).f.a.h(i);
            default:
                return ((o4f) obj).I(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ze) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((mle) obj).f.a.j(i);
            default:
                return ((o4f) obj).I(i);
        }
    }

    private final void k(int i, int i2) {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }

    private final void o(int i, int i2) {
    }

    private final void p(int i, int i2) {
    }
}
