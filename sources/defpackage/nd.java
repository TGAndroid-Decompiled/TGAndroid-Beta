package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class nd implements stb {
    public final byte a;
    public final Object b;

    public nd(Object obj, byte b) {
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
                return xtb.I.o();
            case 3:
                return ((h98) obj).T;
            case 4:
                return ((jwb) obj).f.a.b();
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
                xtb.q(f, f2, i, i2);
                return;
            case 4:
                ovb ovbVar = ((jwb) this.b).f.a;
                if (ovbVar != null) {
                    ovbVar.c(f, f2, i, i2);
                    return;
                } else {
                    xtb.q(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        byte b = this.a;
        return xtb.v3;
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return xtb.T0(str);
            case 3:
                return xtb.T0(str);
            case 4:
                return ((jwb) this.b).f.a.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return mka.C0;
    }

    @Override
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((jwb) obj).f.a.i(i);
            default:
                return ((lfc) obj).I(i);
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
                h98 h98Var = (h98) obj;
                if (str.equals("drawableMsgIn")) {
                    return h98Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return h98Var.y;
                }
                stb stbVar = h98Var.s;
                if (stbVar != null) {
                    return stbVar.getDrawable(str);
                }
                return xtb.P0(str);
            case 4:
                nwb nwbVar = ((jwb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return nwbVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return nwbVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return nwbVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return nwbVar.W;
                }
                ovb ovbVar = nwbVar.a;
                if (ovbVar != null) {
                    return ovbVar.getDrawable(str);
                }
                return xtb.P0(str);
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
                return ((jwb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override
    public final int i(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                h98 h98Var = (h98) obj;
                SparseIntArray sparseIntArray = h98Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                stb stbVar = h98Var.s;
                if (stbVar != null) {
                    return stbVar.i(i);
                }
                return xtb.w0(null, i, false);
            case 4:
                return ((jwb) obj).f.a.i(i);
            default:
                return ((lfc) obj).I(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final int k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((jwb) obj).f.a.k(i);
            default:
                return ((lfc) obj).I(i);
        }
    }

    private final void a(int i, int i2) {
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
