package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class af implements h8c {
    public final byte a;
    public final Object b;

    public af(Object obj, byte b) {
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
                return l8c.I.o();
            case 3:
                return ((dl8) obj).W;
            case 4:
                return ((dbc) obj).f.a.a();
        }
    }

    @Override
    public final ColorFilter b() {
        byte b = this.a;
        return l8c.p3;
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return l8c.W0(str);
            case 3:
                return l8c.W0(str);
            case 4:
                return ((dbc) this.b).f.a.c(str);
        }
    }

    @Override
    public final mra d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                return l8c.X;
            case 4:
                iac iacVar = ((dbc) this.b).f.a;
                if (iacVar != null) {
                    return iacVar.c;
                }
                return l8c.X;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return yxa.B0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ef) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((dbc) obj).f.a.h(i);
            default:
                return ((suc) obj).I(i);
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
                return ((dbc) this.b).f.a.g();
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
                dl8 dl8Var = (dl8) obj;
                if (str.equals("drawableMsgIn")) {
                    return dl8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return dl8Var.y;
                }
                h8c h8cVar = dl8Var.s;
                if (h8cVar != null) {
                    return h8cVar.getDrawable(str);
                }
                return l8c.R0(str);
            case 4:
                hbc hbcVar = ((dbc) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return hbcVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return hbcVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return hbcVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return hbcVar.Z;
                }
                iac iacVar = hbcVar.a;
                if (iacVar != null) {
                    return iacVar.getDrawable(str);
                }
                return l8c.R0(str);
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
                return ((ef) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yx1) obj).getThemedColor(i);
            case 3:
                dl8 dl8Var = (dl8) obj;
                SparseIntArray sparseIntArray = dl8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                h8c h8cVar = dl8Var.s;
                if (h8cVar != null) {
                    return h8cVar.h(i);
                }
                return l8c.v0(null, i, false);
            case 4:
                return ((dbc) obj).f.a.h(i);
            default:
                return ((suc) obj).I(i);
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
                return ((ef) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((yx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((dbc) obj).f.a.j(i);
            default:
                return ((suc) obj).I(i);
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
