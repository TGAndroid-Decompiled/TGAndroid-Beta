package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class tl5 implements kqb {
    public final byte a;
    public Object b;
    public Object c;

    public tl5(kqb kqbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = kqbVar;
        k();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return pqb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                pqb.q(f, f2, i, i2);
                return;
            default:
                kqb kqbVar = (kqb) this.c;
                if (kqbVar == null) {
                    pqb.q(f, f2, i, i2);
                    return;
                } else {
                    kqbVar.b(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter c() {
        switch (this.a) {
            case 0:
                return pqb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                kqb kqbVar = (kqb) this.c;
                if (kqbVar == null) {
                    return pqb.v3;
                }
                return kqbVar.c();
        }
    }

    @Override
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
                return pqb.T0(str);
            case 1:
                return ((g63) this.c).d(str);
            default:
                kqb kqbVar = (kqb) this.c;
                if (kqbVar == null) {
                    return pqb.T0(str);
                }
                return kqbVar.d(str);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return kha.D0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                kqb kqbVar = (kqb) this.c;
                if (kqbVar == null) {
                    return pqb.w0(null, i, false);
                }
                return kqbVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                kqb kqbVar = (kqb) this.c;
                if (kqbVar == null) {
                    return pqb.b1();
                }
                return kqbVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                kqb kqbVar = (kqb) this.c;
                if (kqbVar == null) {
                    return pqb.P0(str);
                }
                return kqbVar.getDrawable(str);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                return pqb.u0(i);
            case 1:
                if (i == pqb.G8) {
                    return -14145495;
                }
                if (i != pqb.E8) {
                    if (i == pqb.h5) {
                        return -14737633;
                    }
                    if (i == pqb.j5) {
                        return -592138;
                    }
                    if (i == pqb.r5) {
                        return -8553091;
                    }
                    if (i == pqb.zf) {
                        return -16777216;
                    }
                    if (i == pqb.Cf) {
                        return -1610612736;
                    }
                    if (i == pqb.Ff || i == pqb.Jf || i == pqb.Ef) {
                        return -9539985;
                    }
                    if (i != pqb.G6) {
                        int i2 = pqb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == pqb.i6) {
                            return 536870911;
                        }
                        if (i != pqb.wi && i != pqb.vi && i != pqb.xi) {
                            if (i == pqb.yi) {
                                return 352321535;
                            }
                            if (i != pqb.Bf && i != i2) {
                                if (i == pqb.Af) {
                                    return 780633991;
                                }
                                if (i == pqb.a7) {
                                    return -15921907;
                                }
                                g63 g63Var = (g63) this.c;
                                if (g63Var != null) {
                                    return g63Var.h(i);
                                }
                                return pqb.w0(null, i, false);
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
                kqb kqbVar = (kqb) this.c;
                if (kqbVar == null) {
                    return pqb.w0(null, i, false);
                }
                return kqbVar.h(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                kqb kqbVar = (kqb) this.c;
                if (kqbVar != null) {
                    kqbVar.i(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                kqb kqbVar = (kqb) this.c;
                if (kqbVar == null) {
                    return pqb.w0(null, i, false);
                }
                return kqbVar.j(i);
        }
    }

    public tl5() {
        this.a = (byte) 0;
    }

    public tl5(g63 g63Var) {
        this.a = (byte) 1;
        this.c = g63Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
