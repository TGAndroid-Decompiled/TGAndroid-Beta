package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class hr5 implements wie {
    public final byte a;
    public Object b;
    public Object c;

    public hr5(wie wieVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = wieVar;
        k();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return aje.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return aje.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                wie wieVar = (wie) this.c;
                if (wieVar == null) {
                    return aje.p3;
                }
                return wieVar.b();
        }
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return aje.W0(str);
            case 1:
                return ((x73) this.c).c(str);
            default:
                wie wieVar = (wie) this.c;
                if (wieVar == null) {
                    return aje.W0(str);
                }
                return wieVar.c(str);
        }
    }

    @Override
    public bha d() {
        switch (this.a) {
            case 0:
                return aje.X;
            case 1:
                return ((x73) this.c).d();
            default:
                return aje.M0((wie) this.c);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return fna.B0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                wie wieVar = (wie) this.c;
                if (wieVar == null) {
                    return aje.v0(null, i, false);
                }
                return wieVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                wie wieVar = (wie) this.c;
                if (wieVar == null) {
                    return aje.X.e();
                }
                return wieVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                wie wieVar = (wie) this.c;
                if (wieVar == null) {
                    return aje.R0(str);
                }
                return wieVar.getDrawable(str);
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
                return aje.t0(i);
            case 1:
                if (i == aje.A8) {
                    return -14145495;
                }
                if (i != aje.y8) {
                    if (i == aje.b5) {
                        return -14737633;
                    }
                    if (i == aje.d5) {
                        return -592138;
                    }
                    if (i == aje.l5) {
                        return -8553091;
                    }
                    if (i == aje.tf) {
                        return -16777216;
                    }
                    if (i == aje.wf) {
                        return -1610612736;
                    }
                    if (i == aje.zf || i == aje.Df || i == aje.yf) {
                        return -9539985;
                    }
                    if (i != aje.A6) {
                        int i2 = aje.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == aje.c6) {
                            return 536870911;
                        }
                        if (i != aje.oi && i != aje.ni && i != aje.pi) {
                            if (i == aje.qi) {
                                return 352321535;
                            }
                            if (i != aje.vf && i != i2) {
                                if (i == aje.uf) {
                                    return 780633991;
                                }
                                if (i == aje.U6) {
                                    return -15921907;
                                }
                                x73 x73Var = (x73) this.c;
                                if (x73Var != null) {
                                    return x73Var.h(i);
                                }
                                return aje.v0(null, i, false);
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
                wie wieVar = (wie) this.c;
                if (wieVar == null) {
                    return aje.v0(null, i, false);
                }
                return wieVar.h(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                wie wieVar = (wie) this.c;
                if (wieVar != null) {
                    wieVar.i(i, i2);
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
                wie wieVar = (wie) this.c;
                if (wieVar == null) {
                    return aje.v0(null, i, false);
                }
                return wieVar.j(i);
        }
    }

    public hr5() {
        this.a = (byte) 0;
    }

    public hr5(x73 x73Var) {
        this.a = (byte) 1;
        this.c = x73Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
