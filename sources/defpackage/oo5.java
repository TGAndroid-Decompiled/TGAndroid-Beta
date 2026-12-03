package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class oo5 implements rtb {
    public final byte a;
    public Object b;
    public Object c;

    public oo5(rtb rtbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = rtbVar;
        a();
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return wtb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                wtb.q(f, f2, i, i2);
                return;
            default:
                rtb rtbVar = (rtb) this.c;
                if (rtbVar == null) {
                    wtb.q(f, f2, i, i2);
                    return;
                } else {
                    rtbVar.c(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return wtb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                rtb rtbVar = (rtb) this.c;
                if (rtbVar == null) {
                    return wtb.v3;
                }
                return rtbVar.d();
        }
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return wtb.T0(str);
            case 1:
                return ((w73) this.c).e(str);
            default:
                rtb rtbVar = (rtb) this.c;
                if (rtbVar == null) {
                    return wtb.T0(str);
                }
                return rtbVar.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return lka.C0;
    }

    @Override
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                rtb rtbVar = (rtb) this.c;
                if (rtbVar == null) {
                    return wtb.w0(null, i, false);
                }
                return rtbVar.g(i);
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                rtb rtbVar = (rtb) this.c;
                if (rtbVar == null) {
                    return wtb.P0(str);
                }
                return rtbVar.getDrawable(str);
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                rtb rtbVar = (rtb) this.c;
                if (rtbVar == null) {
                    return wtb.b1();
                }
                return rtbVar.h();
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
                return wtb.u0(i);
            case 1:
                if (i == wtb.G8) {
                    return -14145495;
                }
                if (i != wtb.E8) {
                    if (i == wtb.h5) {
                        return -14737633;
                    }
                    if (i == wtb.j5) {
                        return -592138;
                    }
                    if (i == wtb.r5) {
                        return -8553091;
                    }
                    if (i == wtb.zf) {
                        return -16777216;
                    }
                    if (i == wtb.Cf) {
                        return -1610612736;
                    }
                    if (i == wtb.Ff || i == wtb.Jf || i == wtb.Ef) {
                        return -9539985;
                    }
                    if (i != wtb.G6) {
                        int i2 = wtb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == wtb.i6) {
                            return 536870911;
                        }
                        if (i != wtb.wi && i != wtb.vi && i != wtb.xi) {
                            if (i == wtb.yi) {
                                return 352321535;
                            }
                            if (i != wtb.Bf && i != i2) {
                                if (i == wtb.Af) {
                                    return 780633991;
                                }
                                if (i == wtb.a7) {
                                    return -15921907;
                                }
                                w73 w73Var = (w73) this.c;
                                if (w73Var != null) {
                                    return w73Var.i(i);
                                }
                                return wtb.w0(null, i, false);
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
                rtb rtbVar = (rtb) this.c;
                if (rtbVar == null) {
                    return wtb.w0(null, i, false);
                }
                return rtbVar.i(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                rtb rtbVar = (rtb) this.c;
                if (rtbVar != null) {
                    rtbVar.j(i, i2);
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
                rtb rtbVar = (rtb) this.c;
                if (rtbVar == null) {
                    return wtb.w0(null, i, false);
                }
                return rtbVar.k(i);
        }
    }

    public oo5() {
        this.a = (byte) 0;
    }

    public oo5(w73 w73Var) {
        this.a = (byte) 1;
        this.c = w73Var;
    }

    public void a() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
