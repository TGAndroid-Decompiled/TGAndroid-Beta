package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class rr5 implements k0c {
    public final byte a;
    public Object b;
    public Object c;

    public rr5(k0c k0cVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = k0cVar;
        k();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return p0c.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return p0c.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                k0c k0cVar = (k0c) this.c;
                if (k0cVar == null) {
                    return p0c.p3;
                }
                return k0cVar.b();
        }
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return p0c.V0(str);
            case 1:
                return ((n83) this.c).c(str);
            default:
                k0c k0cVar = (k0c) this.c;
                if (k0cVar == null) {
                    return p0c.V0(str);
                }
                return k0cVar.c(str);
        }
    }

    @Override
    public final uja d() {
        switch (this.a) {
            case 0:
                return p0c.X;
            case 1:
                return ((n83) this.c).d();
            default:
                return p0c.M0((k0c) this.c);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return hqa.B0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                k0c k0cVar = (k0c) this.c;
                if (k0cVar == null) {
                    return p0c.v0(null, i, false);
                }
                return k0cVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                k0c k0cVar = (k0c) this.c;
                if (k0cVar == null) {
                    return p0c.X.e();
                }
                return k0cVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                k0c k0cVar = (k0c) this.c;
                if (k0cVar == null) {
                    return p0c.Q0(str);
                }
                return k0cVar.getDrawable(str);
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
                return p0c.t0(i);
            case 1:
                if (i == p0c.A8) {
                    return -14145495;
                }
                if (i != p0c.y8) {
                    if (i == p0c.b5) {
                        return -14737633;
                    }
                    if (i == p0c.d5) {
                        return -592138;
                    }
                    if (i == p0c.l5) {
                        return -8553091;
                    }
                    if (i == p0c.tf) {
                        return -16777216;
                    }
                    if (i == p0c.wf) {
                        return -1610612736;
                    }
                    if (i == p0c.zf || i == p0c.Df || i == p0c.yf) {
                        return -9539985;
                    }
                    if (i != p0c.A6) {
                        int i2 = p0c.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == p0c.c6) {
                            return 536870911;
                        }
                        if (i != p0c.oi && i != p0c.ni && i != p0c.pi) {
                            if (i == p0c.qi) {
                                return 352321535;
                            }
                            if (i != p0c.vf && i != i2) {
                                if (i == p0c.uf) {
                                    return 780633991;
                                }
                                if (i == p0c.U6) {
                                    return -15921907;
                                }
                                n83 n83Var = (n83) this.c;
                                if (n83Var != null) {
                                    return n83Var.h(i);
                                }
                                return p0c.v0(null, i, false);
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
                k0c k0cVar = (k0c) this.c;
                if (k0cVar == null) {
                    return p0c.v0(null, i, false);
                }
                return k0cVar.h(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                k0c k0cVar = (k0c) this.c;
                if (k0cVar != null) {
                    k0cVar.i(i, i2);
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
                k0c k0cVar = (k0c) this.c;
                if (k0cVar == null) {
                    return p0c.v0(null, i, false);
                }
                return k0cVar.j(i);
        }
    }

    public rr5() {
        this.a = (byte) 0;
    }

    public rr5(n83 n83Var) {
        this.a = (byte) 1;
        this.c = n83Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
