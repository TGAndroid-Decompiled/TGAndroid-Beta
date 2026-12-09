package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class hq5 implements iwb {
    public final byte a;
    public Object b;
    public Object c;

    public hq5(iwb iwbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = iwbVar;
        a();
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return nwb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                nwb.q(f, f2, i, i2);
                return;
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar == null) {
                    nwb.q(f, f2, i, i2);
                    return;
                } else {
                    iwbVar.c(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return nwb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar == null) {
                    return nwb.v3;
                }
                return iwbVar.d();
        }
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return nwb.U0(str);
            case 1:
                return ((g83) this.c).e(str);
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar == null) {
                    return nwb.U0(str);
                }
                return iwbVar.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return bna.C0;
    }

    @Override
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return j(i);
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar == null) {
                    return nwb.x0(null, i, false);
                }
                return iwbVar.g(i);
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar == null) {
                    return nwb.Q0(str);
                }
                return iwbVar.getDrawable(str);
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar == null) {
                    return nwb.d1();
                }
                return iwbVar.h();
        }
    }

    @Override
    public final iwb i() {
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
                return nwb.v0(i);
            case 1:
                if (i == nwb.G8) {
                    return -14145495;
                }
                if (i != nwb.E8) {
                    if (i == nwb.h5) {
                        return -14737633;
                    }
                    if (i == nwb.j5) {
                        return -592138;
                    }
                    if (i == nwb.r5) {
                        return -8553091;
                    }
                    if (i == nwb.zf) {
                        return -16777216;
                    }
                    if (i == nwb.Cf) {
                        return -1610612736;
                    }
                    if (i == nwb.Ff || i == nwb.Jf || i == nwb.Ef) {
                        return -9539985;
                    }
                    if (i != nwb.G6) {
                        int i2 = nwb.Bi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == nwb.i6) {
                            return 536870911;
                        }
                        if (i != nwb.ui && i != nwb.ti && i != nwb.vi) {
                            if (i == nwb.wi) {
                                return 352321535;
                            }
                            if (i != nwb.Bf && i != i2) {
                                if (i == nwb.Af) {
                                    return 780633991;
                                }
                                if (i == nwb.a7) {
                                    return -15921907;
                                }
                                g83 g83Var = (g83) this.c;
                                if (g83Var != null) {
                                    return g83Var.j(i);
                                }
                                return nwb.x0(null, i, false);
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
                iwb iwbVar = (iwb) this.c;
                if (iwbVar == null) {
                    return nwb.x0(null, i, false);
                }
                return iwbVar.j(i);
        }
    }

    @Override
    public final void k(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                iwb iwbVar = (iwb) this.c;
                if (iwbVar != null) {
                    iwbVar.k(i, i2);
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
                iwb iwbVar = (iwb) this.c;
                if (iwbVar == null) {
                    return nwb.x0(null, i, false);
                }
                return iwbVar.l(i);
        }
    }

    public hq5() {
        this.a = (byte) 0;
    }

    public hq5(g83 g83Var) {
        this.a = (byte) 1;
        this.c = g83Var;
    }

    public void a() {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }
}
