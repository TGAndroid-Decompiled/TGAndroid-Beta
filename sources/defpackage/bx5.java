package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class bx5 implements z6c {
    public final byte a;
    public Object b;
    public Object c;

    public bx5(z6c z6cVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = z6cVar;
        k();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return d7c.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return d7c.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                z6c z6cVar = (z6c) this.c;
                if (z6cVar == null) {
                    return d7c.p3;
                }
                return z6cVar.b();
        }
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return d7c.W0(str);
            case 1:
                return ((ab3) this.c).c(str);
            default:
                z6c z6cVar = (z6c) this.c;
                if (z6cVar == null) {
                    return d7c.W0(str);
                }
                return z6cVar.c(str);
        }
    }

    @Override
    public mqa d() {
        switch (this.a) {
            case 0:
                return d7c.X;
            case 1:
                return ((ab3) this.c).d();
            default:
                return d7c.M0((z6c) this.c);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return xwa.B0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                z6c z6cVar = (z6c) this.c;
                if (z6cVar == null) {
                    return d7c.v0(null, i, false);
                }
                return z6cVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                z6c z6cVar = (z6c) this.c;
                if (z6cVar == null) {
                    return d7c.X.e();
                }
                return z6cVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                z6c z6cVar = (z6c) this.c;
                if (z6cVar == null) {
                    return d7c.R0(str);
                }
                return z6cVar.getDrawable(str);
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
                return d7c.t0(i);
            case 1:
                if (i == d7c.A8) {
                    return -14145495;
                }
                if (i != d7c.y8) {
                    if (i == d7c.b5) {
                        return -14737633;
                    }
                    if (i == d7c.d5) {
                        return -592138;
                    }
                    if (i == d7c.l5) {
                        return -8553091;
                    }
                    if (i == d7c.tf) {
                        return -16777216;
                    }
                    if (i == d7c.wf) {
                        return -1610612736;
                    }
                    if (i == d7c.zf || i == d7c.Df || i == d7c.yf) {
                        return -9539985;
                    }
                    if (i != d7c.A6) {
                        int i2 = d7c.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == d7c.c6) {
                            return 536870911;
                        }
                        if (i != d7c.oi && i != d7c.ni && i != d7c.pi) {
                            if (i == d7c.qi) {
                                return 352321535;
                            }
                            if (i != d7c.vf && i != i2) {
                                if (i == d7c.uf) {
                                    return 780633991;
                                }
                                if (i == d7c.U6) {
                                    return -15921907;
                                }
                                ab3 ab3Var = (ab3) this.c;
                                if (ab3Var != null) {
                                    return ab3Var.h(i);
                                }
                                return d7c.v0(null, i, false);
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
                z6c z6cVar = (z6c) this.c;
                if (z6cVar == null) {
                    return d7c.v0(null, i, false);
                }
                return z6cVar.h(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                z6c z6cVar = (z6c) this.c;
                if (z6cVar != null) {
                    z6cVar.i(i, i2);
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
                z6c z6cVar = (z6c) this.c;
                if (z6cVar == null) {
                    return d7c.v0(null, i, false);
                }
                return z6cVar.j(i);
        }
    }

    public bx5() {
        this.a = (byte) 0;
    }

    public bx5(ab3 ab3Var) {
        this.a = (byte) 1;
        this.c = ab3Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
