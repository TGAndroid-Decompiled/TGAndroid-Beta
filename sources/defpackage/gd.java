package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class gd implements trb {
    public final byte a;
    public final Object b;

    public gd(Object obj, byte b) {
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
                return xrb.I.o();
            case 3:
                return ((n78) obj).T;
            case 4:
                return ((jub) obj).f.a.a();
        }
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                xrb.q(f, f2, i, i2);
                return;
            case 4:
                otb otbVar = ((jub) this.b).f.a;
                if (otbVar != null) {
                    otbVar.b(f, f2, i, i2);
                    return;
                } else {
                    xrb.q(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter c() {
        byte b = this.a;
        return xrb.v3;
    }

    @Override
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return xrb.T0(str);
            case 3:
                return xrb.T0(str);
            case 4:
                return ((jub) this.b).f.a.d(str);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return qia.D0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((id) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((jub) obj).f.a.h(i);
            default:
                return ((jdc) obj).I(i);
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
                return ((jub) this.b).f.a.g();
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
                n78 n78Var = (n78) obj;
                if (str.equals("drawableMsgIn")) {
                    return n78Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return n78Var.y;
                }
                trb trbVar = n78Var.s;
                if (trbVar != null) {
                    return trbVar.getDrawable(str);
                }
                return xrb.P0(str);
            case 4:
                nub nubVar = ((jub) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return nubVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return nubVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return nubVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return nubVar.W;
                }
                otb otbVar = nubVar.a;
                if (otbVar != null) {
                    return otbVar.getDrawable(str);
                }
                return xrb.P0(str);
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
                return ((id) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                n78 n78Var = (n78) obj;
                SparseIntArray sparseIntArray = n78Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                trb trbVar = n78Var.s;
                if (trbVar != null) {
                    return trbVar.h(i);
                }
                return xrb.w0(null, i, false);
            case 4:
                return ((jub) obj).f.a.h(i);
            default:
                return ((jdc) obj).I(i);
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
                return ((id) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((jub) obj).f.a.j(i);
            default:
                return ((jdc) obj).I(i);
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
