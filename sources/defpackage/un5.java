package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class un5 implements vsb {
    public final byte a;
    public Object b;
    public Object c;

    public un5(vsb vsbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = vsbVar;
        a();
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return zsb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                zsb.q(f, f2, i, i2);
                return;
            default:
                vsb vsbVar = (vsb) this.c;
                if (vsbVar == null) {
                    zsb.q(f, f2, i, i2);
                    return;
                } else {
                    vsbVar.c(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return zsb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                vsb vsbVar = (vsb) this.c;
                if (vsbVar == null) {
                    return zsb.v3;
                }
                return vsbVar.d();
        }
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return zsb.T0(str);
            case 1:
                return ((d73) this.c).e(str);
            default:
                vsb vsbVar = (vsb) this.c;
                if (vsbVar == null) {
                    return zsb.T0(str);
                }
                return vsbVar.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return sja.D0;
    }

    @Override
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                vsb vsbVar = (vsb) this.c;
                if (vsbVar == null) {
                    return zsb.w0(null, i, false);
                }
                return vsbVar.g(i);
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                vsb vsbVar = (vsb) this.c;
                if (vsbVar == null) {
                    return zsb.P0(str);
                }
                return vsbVar.getDrawable(str);
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                vsb vsbVar = (vsb) this.c;
                if (vsbVar == null) {
                    return zsb.b1();
                }
                return vsbVar.h();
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
                return zsb.u0(i);
            case 1:
                if (i == zsb.G8) {
                    return -14145495;
                }
                if (i != zsb.E8) {
                    if (i == zsb.h5) {
                        return -14737633;
                    }
                    if (i == zsb.j5) {
                        return -592138;
                    }
                    if (i == zsb.r5) {
                        return -8553091;
                    }
                    if (i == zsb.zf) {
                        return -16777216;
                    }
                    if (i == zsb.Cf) {
                        return -1610612736;
                    }
                    if (i == zsb.Ff || i == zsb.Jf || i == zsb.Ef) {
                        return -9539985;
                    }
                    if (i != zsb.G6) {
                        int i2 = zsb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == zsb.i6) {
                            return 536870911;
                        }
                        if (i != zsb.wi && i != zsb.vi && i != zsb.xi) {
                            if (i == zsb.yi) {
                                return 352321535;
                            }
                            if (i != zsb.Bf && i != i2) {
                                if (i == zsb.Af) {
                                    return 780633991;
                                }
                                if (i == zsb.a7) {
                                    return -15921907;
                                }
                                d73 d73Var = (d73) this.c;
                                if (d73Var != null) {
                                    return d73Var.i(i);
                                }
                                return zsb.w0(null, i, false);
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
                vsb vsbVar = (vsb) this.c;
                if (vsbVar == null) {
                    return zsb.w0(null, i, false);
                }
                return vsbVar.i(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                vsb vsbVar = (vsb) this.c;
                if (vsbVar != null) {
                    vsbVar.j(i, i2);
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
                vsb vsbVar = (vsb) this.c;
                if (vsbVar == null) {
                    return zsb.w0(null, i, false);
                }
                return vsbVar.k(i);
        }
    }

    public un5() {
        this.a = (byte) 0;
    }

    public un5(d73 d73Var) {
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
