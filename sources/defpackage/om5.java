package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class om5 implements wqb {
    public final byte a;
    public Object b;
    public Object c;

    public om5(wqb wqbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = wqbVar;
        k();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return brb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                brb.q(f, f2, i, i2);
                return;
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar == null) {
                    brb.q(f, f2, i, i2);
                    return;
                } else {
                    wqbVar.b(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter c() {
        switch (this.a) {
            case 0:
                return brb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar == null) {
                    return brb.v3;
                }
                return wqbVar.c();
        }
    }

    @Override
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
                return brb.T0(str);
            case 1:
                return ((f73) this.c).d(str);
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar == null) {
                    return brb.T0(str);
                }
                return wqbVar.d(str);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return rha.D0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar == null) {
                    return brb.w0(null, i, false);
                }
                return wqbVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar == null) {
                    return brb.b1();
                }
                return wqbVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar == null) {
                    return brb.P0(str);
                }
                return wqbVar.getDrawable(str);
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
                return brb.u0(i);
            case 1:
                if (i == brb.G8) {
                    return -14145495;
                }
                if (i != brb.E8) {
                    if (i == brb.h5) {
                        return -14737633;
                    }
                    if (i == brb.j5) {
                        return -592138;
                    }
                    if (i == brb.r5) {
                        return -8553091;
                    }
                    if (i == brb.zf) {
                        return -16777216;
                    }
                    if (i == brb.Cf) {
                        return -1610612736;
                    }
                    if (i == brb.Ff || i == brb.Jf || i == brb.Ef) {
                        return -9539985;
                    }
                    if (i != brb.G6) {
                        int i2 = brb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == brb.i6) {
                            return 536870911;
                        }
                        if (i != brb.wi && i != brb.vi && i != brb.xi) {
                            if (i == brb.yi) {
                                return 352321535;
                            }
                            if (i != brb.Bf && i != i2) {
                                if (i == brb.Af) {
                                    return 780633991;
                                }
                                if (i == brb.a7) {
                                    return -15921907;
                                }
                                f73 f73Var = (f73) this.c;
                                if (f73Var != null) {
                                    return f73Var.h(i);
                                }
                                return brb.w0(null, i, false);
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
                wqb wqbVar = (wqb) this.c;
                if (wqbVar == null) {
                    return brb.w0(null, i, false);
                }
                return wqbVar.h(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                wqb wqbVar = (wqb) this.c;
                if (wqbVar != null) {
                    wqbVar.i(i, i2);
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
                wqb wqbVar = (wqb) this.c;
                if (wqbVar == null) {
                    return brb.w0(null, i, false);
                }
                return wqbVar.j(i);
        }
    }

    public om5() {
        this.a = (byte) 0;
    }

    public om5(f73 f73Var) {
        this.a = (byte) 1;
        this.c = f73Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
