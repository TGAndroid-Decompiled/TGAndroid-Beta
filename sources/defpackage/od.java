package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class od implements hvb {
    public final byte a;
    public final Object b;

    public od(Object obj, byte b) {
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
                return lvb.I.o();
            case 3:
                return ((pa8) obj).T;
            case 4:
                return ((yxb) obj).f.a.b();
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
                lvb.q(f, f2, i, i2);
                return;
            case 4:
                dxb dxbVar = ((yxb) this.b).f.a;
                if (dxbVar != null) {
                    dxbVar.c(f, f2, i, i2);
                    return;
                } else {
                    lvb.q(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        byte b = this.a;
        return lvb.v3;
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return lvb.T0(str);
            case 3:
                return lvb.T0(str);
            case 4:
                return ((yxb) this.b).f.a.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return tla.C0;
    }

    @Override
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((qd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((yxb) obj).f.a.i(i);
            default:
                return ((ahc) obj).I(i);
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
                pa8 pa8Var = (pa8) obj;
                if (str.equals("drawableMsgIn")) {
                    return pa8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return pa8Var.y;
                }
                hvb hvbVar = pa8Var.s;
                if (hvbVar != null) {
                    return hvbVar.getDrawable(str);
                }
                return lvb.P0(str);
            case 4:
                cyb cybVar = ((yxb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return cybVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return cybVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return cybVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return cybVar.W;
                }
                dxb dxbVar = cybVar.a;
                if (dxbVar != null) {
                    return dxbVar.getDrawable(str);
                }
                return lvb.P0(str);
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
                return ((yxb) this.b).f.a.h();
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
                return ((qd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                pa8 pa8Var = (pa8) obj;
                SparseIntArray sparseIntArray = pa8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                hvb hvbVar = pa8Var.s;
                if (hvbVar != null) {
                    return hvbVar.i(i);
                }
                return lvb.w0(null, i, false);
            case 4:
                return ((yxb) obj).f.a.i(i);
            default:
                return ((ahc) obj).I(i);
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
                return ((qd) obj).e(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((bw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((yxb) obj).f.a.k(i);
            default:
                return ((ahc) obj).I(i);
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
