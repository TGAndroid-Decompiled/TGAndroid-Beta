package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class fd implements kqb {
    public final byte a;
    public final Object b;

    public fd(Object obj, byte b) {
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
                return pqb.I.o();
            case 3:
                return ((g68) obj).T;
            case 4:
                return ((btb) obj).f.a.a();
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
                pqb.q(f, f2, i, i2);
                return;
            case 4:
                gsb gsbVar = ((btb) this.b).f.a;
                if (gsbVar != null) {
                    gsbVar.b(f, f2, i, i2);
                    return;
                } else {
                    pqb.q(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter c() {
        byte b = this.a;
        return pqb.v3;
    }

    @Override
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return pqb.T0(str);
            case 3:
                return pqb.T0(str);
            case 4:
                return ((btb) this.b).f.a.d(str);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return kha.D0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((hd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((btb) obj).f.a.h(i);
            default:
                return ((ccc) obj).I(i);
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
                return ((btb) this.b).f.a.g();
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
                g68 g68Var = (g68) obj;
                if (str.equals("drawableMsgIn")) {
                    return g68Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return g68Var.y;
                }
                kqb kqbVar = g68Var.s;
                if (kqbVar != null) {
                    return kqbVar.getDrawable(str);
                }
                return pqb.P0(str);
            case 4:
                ftb ftbVar = ((btb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return ftbVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return ftbVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return ftbVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return ftbVar.W;
                }
                gsb gsbVar = ftbVar.a;
                if (gsbVar != null) {
                    return gsbVar.getDrawable(str);
                }
                return pqb.P0(str);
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
                return ((hd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                g68 g68Var = (g68) obj;
                SparseIntArray sparseIntArray = g68Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                kqb kqbVar = g68Var.s;
                if (kqbVar != null) {
                    return kqbVar.h(i);
                }
                return pqb.w0(null, i, false);
            case 4:
                return ((btb) obj).f.a.h(i);
            default:
                return ((ccc) obj).I(i);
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
                return ((hd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((cv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((btb) obj).f.a.j(i);
            default:
                return ((ccc) obj).I(i);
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
