package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class ae implements f6c {
    public final byte a;
    public final Object b;

    public ae(Object obj, byte b) {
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
                return j6c.I.o();
            case 3:
                return ((qj8) obj).W;
            case 4:
                return ((b9c) obj).f.a.a();
        }
    }

    @Override
    public final ColorFilter b() {
        byte b = this.a;
        return j6c.p3;
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return j6c.U0(str);
            case 3:
                return j6c.U0(str);
            case 4:
                return ((b9c) this.b).f.a.c(str);
        }
    }

    @Override
    public final vpa d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                return j6c.X;
            case 4:
                g8c g8cVar = ((b9c) this.b).f.a;
                if (g8cVar != null) {
                    return g8cVar.c;
                }
                return j6c.X;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return hwa.C0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ee) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((b9c) obj).f.a.i(i);
            default:
                return ((ksc) obj).I(i);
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
                return ((b9c) this.b).f.a.g();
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
                qj8 qj8Var = (qj8) obj;
                if (str.equals("drawableMsgIn")) {
                    return qj8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return qj8Var.y;
                }
                f6c f6cVar = qj8Var.s;
                if (f6cVar != null) {
                    return f6cVar.getDrawable(str);
                }
                return j6c.P0(str);
            case 4:
                f9c f9cVar = ((b9c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return f9cVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return f9cVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return f9cVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return f9cVar.Z;
                }
                g8c g8cVar = f9cVar.a;
                if (g8cVar != null) {
                    return g8cVar.getDrawable(str);
                }
                return j6c.P0(str);
            default:
                return null;
        }
    }

    @Override
    public final f6c h() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int i(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ee) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zw1) obj).getThemedColor(i);
            case 3:
                qj8 qj8Var = (qj8) obj;
                SparseIntArray sparseIntArray = qj8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                f6c f6cVar = qj8Var.s;
                if (f6cVar != null) {
                    return f6cVar.i(i);
                }
                return j6c.v0(null, i, false);
            case 4:
                return ((b9c) obj).f.a.i(i);
            default:
                return ((ksc) obj).I(i);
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
                return ((ee) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((b9c) obj).f.a.k(i);
            default:
                return ((ksc) obj).I(i);
        }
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

    private final void q(int i, int i2) {
    }
}
