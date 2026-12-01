package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class un5 implements atb {
    public final byte a;
    public Object b;
    public Object c;

    public un5(atb atbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = atbVar;
        a();
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return etb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                etb.q(f, f2, i, i2);
                return;
            default:
                atb atbVar = (atb) this.c;
                if (atbVar == null) {
                    etb.q(f, f2, i, i2);
                    return;
                } else {
                    atbVar.c(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return etb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                atb atbVar = (atb) this.c;
                if (atbVar == null) {
                    return etb.v3;
                }
                return atbVar.d();
        }
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return etb.T0(str);
            case 1:
                return ((d73) this.c).e(str);
            default:
                atb atbVar = (atb) this.c;
                if (atbVar == null) {
                    return etb.T0(str);
                }
                return atbVar.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return wja.D0;
    }

    @Override
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                atb atbVar = (atb) this.c;
                if (atbVar == null) {
                    return etb.w0(null, i, false);
                }
                return atbVar.g(i);
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                atb atbVar = (atb) this.c;
                if (atbVar == null) {
                    return etb.P0(str);
                }
                return atbVar.getDrawable(str);
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                atb atbVar = (atb) this.c;
                if (atbVar == null) {
                    return etb.b1();
                }
                return atbVar.h();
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
                return etb.u0(i);
            case 1:
                if (i == etb.G8) {
                    return -14145495;
                }
                if (i != etb.E8) {
                    if (i == etb.h5) {
                        return -14737633;
                    }
                    if (i == etb.j5) {
                        return -592138;
                    }
                    if (i == etb.r5) {
                        return -8553091;
                    }
                    if (i == etb.zf) {
                        return -16777216;
                    }
                    if (i == etb.Cf) {
                        return -1610612736;
                    }
                    if (i == etb.Ff || i == etb.Jf || i == etb.Ef) {
                        return -9539985;
                    }
                    if (i != etb.G6) {
                        int i2 = etb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == etb.i6) {
                            return 536870911;
                        }
                        if (i != etb.wi && i != etb.vi && i != etb.xi) {
                            if (i == etb.yi) {
                                return 352321535;
                            }
                            if (i != etb.Bf && i != i2) {
                                if (i == etb.Af) {
                                    return 780633991;
                                }
                                if (i == etb.a7) {
                                    return -15921907;
                                }
                                d73 d73Var = (d73) this.c;
                                if (d73Var != null) {
                                    return d73Var.i(i);
                                }
                                return etb.w0(null, i, false);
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
                atb atbVar = (atb) this.c;
                if (atbVar == null) {
                    return etb.w0(null, i, false);
                }
                return atbVar.i(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                atb atbVar = (atb) this.c;
                if (atbVar != null) {
                    atbVar.j(i, i2);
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
                atb atbVar = (atb) this.c;
                if (atbVar == null) {
                    return etb.w0(null, i, false);
                }
                return atbVar.k(i);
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
