package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class dp5 implements nvb {
    public final byte a;
    public Object b;
    public Object c;

    public dp5(nvb nvbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = nvbVar;
        a();
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return svb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                svb.q(f, f2, i, i2);
                return;
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar == null) {
                    svb.q(f, f2, i, i2);
                    return;
                } else {
                    nvbVar.c(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return svb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar == null) {
                    return svb.v3;
                }
                return nvbVar.d();
        }
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return svb.U0(str);
            case 1:
                return ((b83) this.c).e(str);
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar == null) {
                    return svb.U0(str);
                }
                return nvbVar.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return fma.C0;
    }

    @Override
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return j(i);
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar == null) {
                    return svb.x0(null, i, false);
                }
                return nvbVar.g(i);
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar == null) {
                    return svb.Q0(str);
                }
                return nvbVar.getDrawable(str);
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar == null) {
                    return svb.d1();
                }
                return nvbVar.h();
        }
    }

    @Override
    public final nvb i() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int j(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                return svb.v0(i);
            case 1:
                if (i == svb.G8) {
                    return -14145495;
                }
                if (i != svb.E8) {
                    if (i == svb.h5) {
                        return -14737633;
                    }
                    if (i == svb.j5) {
                        return -592138;
                    }
                    if (i == svb.r5) {
                        return -8553091;
                    }
                    if (i == svb.zf) {
                        return -16777216;
                    }
                    if (i == svb.Cf) {
                        return -1610612736;
                    }
                    if (i == svb.Ff || i == svb.Jf || i == svb.Ef) {
                        return -9539985;
                    }
                    if (i != svb.G6) {
                        int i2 = svb.Bi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == svb.i6) {
                            return 536870911;
                        }
                        if (i != svb.ui && i != svb.ti && i != svb.vi) {
                            if (i == svb.wi) {
                                return 352321535;
                            }
                            if (i != svb.Bf && i != i2) {
                                if (i == svb.Af) {
                                    return 780633991;
                                }
                                if (i == svb.a7) {
                                    return -15921907;
                                }
                                b83 b83Var = (b83) this.c;
                                if (b83Var != null) {
                                    return b83Var.j(i);
                                }
                                return svb.x0(null, i, false);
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
                nvb nvbVar = (nvb) this.c;
                if (nvbVar == null) {
                    return svb.x0(null, i, false);
                }
                return nvbVar.j(i);
        }
    }

    @Override
    public final void k(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar != null) {
                    nvbVar.k(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final int l(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return j(i);
            default:
                nvb nvbVar = (nvb) this.c;
                if (nvbVar == null) {
                    return svb.x0(null, i, false);
                }
                return nvbVar.l(i);
        }
    }

    public dp5() {
        this.a = (byte) 0;
    }

    public dp5(b83 b83Var) {
        this.a = (byte) 1;
        this.c = b83Var;
    }

    public void a() {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }
}
