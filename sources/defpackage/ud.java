package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class ud implements nvb {
    public final byte a;
    public final Object b;

    public ud(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return svb.I.o();
            case 3:
                return ((wa8) obj).T;
            case 4:
                return ((fyb) obj).f.a.b();
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                svb.q(f, f2, i, i2);
                return;
            case 4:
                kxb kxbVar = ((fyb) this.b).f.a;
                if (kxbVar != null) {
                    kxbVar.c(f, f2, i, i2);
                    return;
                } else {
                    svb.q(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        byte b = this.a;
        return svb.v3;
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return svb.U0(str);
            case 3:
                return svb.U0(str);
            case 4:
                return ((fyb) this.b).f.a.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return fma.C0;
    }

    @Override
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((wd) obj).h(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                return j(i);
            case 4:
                return ((fyb) obj).f.a.j(i);
            default:
                return ((hhc) obj).I(i);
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
                wa8 wa8Var = (wa8) obj;
                if (str.equals("drawableMsgIn")) {
                    return wa8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return wa8Var.y;
                }
                nvb nvbVar = wa8Var.s;
                if (nvbVar != null) {
                    return nvbVar.getDrawable(str);
                }
                return svb.Q0(str);
            case 4:
                jyb jybVar = ((fyb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return jybVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return jybVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return jybVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return jybVar.W;
                }
                kxb kxbVar = jybVar.a;
                if (kxbVar != null) {
                    return kxbVar.getDrawable(str);
                }
                return svb.Q0(str);
            default:
                return null;
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((fyb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override
    public final nvb i() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((wd) obj).h(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                wa8 wa8Var = (wa8) obj;
                SparseIntArray sparseIntArray = wa8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                nvb nvbVar = wa8Var.s;
                if (nvbVar != null) {
                    return nvbVar.j(i);
                }
                return svb.x0(null, i, false);
            case 4:
                return ((fyb) obj).f.a.j(i);
            default:
                return ((hhc) obj).I(i);
        }
    }

    @Override
    public final void k(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final int l(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((wd) obj).h(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                return j(i);
            case 4:
                return ((fyb) obj).f.a.l(i);
            default:
                return ((hhc) obj).I(i);
        }
    }

    private final void a(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }

    private final void o(int i, int i2) {
    }

    private final void p(int i, int i2) {
    }

    private final void q(int i, int i2) {
    }
}
