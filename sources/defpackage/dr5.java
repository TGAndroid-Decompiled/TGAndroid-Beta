package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class dr5 implements yxb {
    public final byte a;
    public Object b;
    public Object c;

    public dr5(yxb yxbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = yxbVar;
        l();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return cyb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return cyb.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                yxb yxbVar = (yxb) this.c;
                if (yxbVar == null) {
                    return cyb.p3;
                }
                return yxbVar.b();
        }
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return cyb.U0(str);
            case 1:
                return ((s83) this.c).c(str);
            default:
                yxb yxbVar = (yxb) this.c;
                if (yxbVar == null) {
                    return cyb.U0(str);
                }
                return yxbVar.c(str);
        }
    }

    @Override
    public final vha d() {
        switch (this.a) {
            case 0:
                return cyb.X;
            case 1:
                return ((s83) this.c).d();
            default:
                return cyb.L0((yxb) this.c);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return goa.C0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                yxb yxbVar = (yxb) this.c;
                if (yxbVar == null) {
                    return cyb.v0(null, i, false);
                }
                return yxbVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                yxb yxbVar = (yxb) this.c;
                if (yxbVar == null) {
                    return cyb.X.e();
                }
                return yxbVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                yxb yxbVar = (yxb) this.c;
                if (yxbVar == null) {
                    return cyb.P0(str);
                }
                return yxbVar.getDrawable(str);
        }
    }

    @Override
    public final yxb h() {
        byte b = this.a;
        return this;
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
                return cyb.t0(i);
            case 1:
                if (i == cyb.A8) {
                    return -14145495;
                }
                if (i != cyb.y8) {
                    if (i == cyb.b5) {
                        return -14737633;
                    }
                    if (i == cyb.d5) {
                        return -592138;
                    }
                    if (i == cyb.l5) {
                        return -8553091;
                    }
                    if (i == cyb.tf) {
                        return -16777216;
                    }
                    if (i == cyb.wf) {
                        return -1610612736;
                    }
                    if (i == cyb.zf || i == cyb.Df || i == cyb.yf) {
                        return -9539985;
                    }
                    if (i != cyb.A6) {
                        int i2 = cyb.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == cyb.c6) {
                            return 536870911;
                        }
                        if (i != cyb.oi && i != cyb.ni && i != cyb.pi) {
                            if (i == cyb.qi) {
                                return 352321535;
                            }
                            if (i != cyb.vf && i != i2) {
                                if (i == cyb.uf) {
                                    return 780633991;
                                }
                                if (i == cyb.U6) {
                                    return -15921907;
                                }
                                s83 s83Var = (s83) this.c;
                                if (s83Var != null) {
                                    return s83Var.i(i);
                                }
                                return cyb.v0(null, i, false);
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
                yxb yxbVar = (yxb) this.c;
                if (yxbVar == null) {
                    return cyb.v0(null, i, false);
                }
                return yxbVar.i(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                yxb yxbVar = (yxb) this.c;
                if (yxbVar != null) {
                    yxbVar.j(i, i2);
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
                yxb yxbVar = (yxb) this.c;
                if (yxbVar == null) {
                    return cyb.v0(null, i, false);
                }
                return yxbVar.k(i);
        }
    }

    public dr5() {
        this.a = (byte) 0;
    }

    public dr5(s83 s83Var) {
        this.a = (byte) 1;
        this.c = s83Var;
    }

    public void l() {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }
}
