package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class ge implements wqb {
    public final byte a;
    public final Object b;

    public ge(Object obj, byte b) {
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
                return brb.I.o();
            case 3:
                return ((p68) obj).T;
            case 4:
                return ((otb) obj).f.a.a();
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
                brb.q(f, f2, i, i2);
                return;
            case 4:
                tsb tsbVar = ((otb) this.b).f.a;
                if (tsbVar != null) {
                    tsbVar.b(f, f2, i, i2);
                    return;
                } else {
                    brb.q(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter c() {
        byte b = this.a;
        return brb.v3;
    }

    @Override
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return brb.T0(str);
            case 3:
                return brb.T0(str);
            case 4:
                return ((otb) this.b).f.a.d(str);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return rha.D0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ie) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((otb) obj).f.a.h(i);
            default:
                return ((ncc) obj).I(i);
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
                return ((otb) this.b).f.a.g();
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
                p68 p68Var = (p68) obj;
                if (str.equals("drawableMsgIn")) {
                    return p68Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return p68Var.y;
                }
                wqb wqbVar = p68Var.s;
                if (wqbVar != null) {
                    return wqbVar.getDrawable(str);
                }
                return brb.P0(str);
            case 4:
                stb stbVar = ((otb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return stbVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return stbVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return stbVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return stbVar.W;
                }
                tsb tsbVar = stbVar.a;
                if (tsbVar != null) {
                    return tsbVar.getDrawable(str);
                }
                return brb.P0(str);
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
                return ((ie) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                p68 p68Var = (p68) obj;
                SparseIntArray sparseIntArray = p68Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                wqb wqbVar = p68Var.s;
                if (wqbVar != null) {
                    return wqbVar.h(i);
                }
                return brb.w0(null, i, false);
            case 4:
                return ((otb) obj).f.a.h(i);
            default:
                return ((ncc) obj).I(i);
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
                return ((ie) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((otb) obj).f.a.j(i);
            default:
                return ((ncc) obj).I(i);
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
