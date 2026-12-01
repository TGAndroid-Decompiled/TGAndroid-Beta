package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class vn5 implements ysb {
    public final byte a;
    public Object b;
    public Object c;

    public vn5(ysb ysbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = ysbVar;
        a();
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return ctb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                ctb.q(f, f2, i, i2);
                return;
            default:
                ysb ysbVar = (ysb) this.c;
                if (ysbVar == null) {
                    ctb.q(f, f2, i, i2);
                    return;
                } else {
                    ysbVar.c(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return ctb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                ysb ysbVar = (ysb) this.c;
                if (ysbVar == null) {
                    return ctb.v3;
                }
                return ysbVar.d();
        }
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return ctb.T0(str);
            case 1:
                return ((d73) this.c).e(str);
            default:
                ysb ysbVar = (ysb) this.c;
                if (ysbVar == null) {
                    return ctb.T0(str);
                }
                return ysbVar.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return vja.D0;
    }

    @Override
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                ysb ysbVar = (ysb) this.c;
                if (ysbVar == null) {
                    return ctb.w0(null, i, false);
                }
                return ysbVar.g(i);
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                ysb ysbVar = (ysb) this.c;
                if (ysbVar == null) {
                    return ctb.P0(str);
                }
                return ysbVar.getDrawable(str);
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                ysb ysbVar = (ysb) this.c;
                if (ysbVar == null) {
                    return ctb.b1();
                }
                return ysbVar.h();
        }
    }

    @Override
    public final int i(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                return ctb.u0(i);
            case 1:
                if (i == ctb.G8) {
                    return -14145495;
                }
                if (i != ctb.E8) {
                    if (i == ctb.h5) {
                        return -14737633;
                    }
                    if (i == ctb.j5) {
                        return -592138;
                    }
                    if (i == ctb.r5) {
                        return -8553091;
                    }
                    if (i == ctb.zf) {
                        return -16777216;
                    }
                    if (i == ctb.Cf) {
                        return -1610612736;
                    }
                    if (i == ctb.Ff || i == ctb.Jf || i == ctb.Ef) {
                        return -9539985;
                    }
                    if (i != ctb.G6) {
                        int i2 = ctb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == ctb.i6) {
                            return 536870911;
                        }
                        if (i != ctb.wi && i != ctb.vi && i != ctb.xi) {
                            if (i == ctb.yi) {
                                return 352321535;
                            }
                            if (i != ctb.Bf && i != i2) {
                                if (i == ctb.Af) {
                                    return 780633991;
                                }
                                if (i == ctb.a7) {
                                    return -15921907;
                                }
                                d73 d73Var = (d73) this.c;
                                if (d73Var != null) {
                                    return d73Var.i(i);
                                }
                                return ctb.w0(null, i, false);
                            }
                            return -7895161;
                        }
                    }
                }
                return -1;
            default:
                SparseIntArray sparseIntArray2 = (SparseIntArray) this.b;
                int indexOfKey2 = sparseIntArray2.indexOfKey(i);
                if (indexOfKey2 >= 0) {
                    return sparseIntArray2.valueAt(indexOfKey2);
                }
                ysb ysbVar = (ysb) this.c;
                if (ysbVar == null) {
                    return ctb.w0(null, i, false);
                }
                return ysbVar.i(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ysb ysbVar = (ysb) this.c;
                if (ysbVar != null) {
                    ysbVar.j(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final int k(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return i(i);
            default:
                ysb ysbVar = (ysb) this.c;
                if (ysbVar == null) {
                    return ctb.w0(null, i, false);
                }
                return ysbVar.k(i);
        }
    }

    public vn5() {
        this.a = (byte) 0;
    }

    public vn5(d73 d73Var) {
        this.a = (byte) 1;
        this.c = d73Var;
    }

    public void a() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
