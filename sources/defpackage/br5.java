package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class br5 implements rxb {
    public final byte a;
    public Object b;
    public Object c;

    public br5(rxb rxbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = rxbVar;
        l();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return vxb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return vxb.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                rxb rxbVar = (rxb) this.c;
                if (rxbVar == null) {
                    return vxb.p3;
                }
                return rxbVar.b();
        }
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return vxb.U0(str);
            case 1:
                return ((s83) this.c).c(str);
            default:
                rxb rxbVar = (rxb) this.c;
                if (rxbVar == null) {
                    return vxb.U0(str);
                }
                return rxbVar.c(str);
        }
    }

    @Override
    public final sha d() {
        switch (this.a) {
            case 0:
                return vxb.X;
            case 1:
                return ((s83) this.c).d();
            default:
                return vxb.L0((rxb) this.c);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return doa.C0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                rxb rxbVar = (rxb) this.c;
                if (rxbVar == null) {
                    return vxb.v0(null, i, false);
                }
                return rxbVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                rxb rxbVar = (rxb) this.c;
                if (rxbVar == null) {
                    return vxb.X.e();
                }
                return rxbVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                rxb rxbVar = (rxb) this.c;
                if (rxbVar == null) {
                    return vxb.P0(str);
                }
                return rxbVar.getDrawable(str);
        }
    }

    @Override
    public final rxb h() {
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
                return vxb.t0(i);
            case 1:
                if (i == vxb.A8) {
                    return -14145495;
                }
                if (i != vxb.y8) {
                    if (i == vxb.b5) {
                        return -14737633;
                    }
                    if (i == vxb.d5) {
                        return -592138;
                    }
                    if (i == vxb.l5) {
                        return -8553091;
                    }
                    if (i == vxb.tf) {
                        return -16777216;
                    }
                    if (i == vxb.wf) {
                        return -1610612736;
                    }
                    if (i == vxb.zf || i == vxb.Df || i == vxb.yf) {
                        return -9539985;
                    }
                    if (i != vxb.A6) {
                        int i2 = vxb.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == vxb.c6) {
                            return 536870911;
                        }
                        if (i != vxb.oi && i != vxb.ni && i != vxb.pi) {
                            if (i == vxb.qi) {
                                return 352321535;
                            }
                            if (i != vxb.vf && i != i2) {
                                if (i == vxb.uf) {
                                    return 780633991;
                                }
                                if (i == vxb.U6) {
                                    return -15921907;
                                }
                                s83 s83Var = (s83) this.c;
                                if (s83Var != null) {
                                    return s83Var.i(i);
                                }
                                return vxb.v0(null, i, false);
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
                rxb rxbVar = (rxb) this.c;
                if (rxbVar == null) {
                    return vxb.v0(null, i, false);
                }
                return rxbVar.i(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                rxb rxbVar = (rxb) this.c;
                if (rxbVar != null) {
                    rxbVar.j(i, i2);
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
                rxb rxbVar = (rxb) this.c;
                if (rxbVar == null) {
                    return vxb.v0(null, i, false);
                }
                return rxbVar.k(i);
        }
    }

    public br5() {
        this.a = (byte) 0;
    }

    public br5(s83 s83Var) {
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
