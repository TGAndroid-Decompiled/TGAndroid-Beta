package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class do5 implements wue {
    public final byte a;
    public Object b;
    public Object c;

    public do5(wue wueVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = wueVar;
        k();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return ave.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return ave.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                wue wueVar = (wue) this.c;
                if (wueVar == null) {
                    return ave.p3;
                }
                return wueVar.b();
        }
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return ave.W0(str);
            case 1:
                return ((j63) this.c).c(str);
            default:
                wue wueVar = (wue) this.c;
                if (wueVar == null) {
                    return ave.W0(str);
                }
                return wueVar.c(str);
        }
    }

    @Override
    public oca d() {
        switch (this.a) {
            case 0:
                return ave.X;
            case 1:
                return ((j63) this.c).d();
            default:
                return ave.M0((wue) this.c);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return oia.B0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                wue wueVar = (wue) this.c;
                if (wueVar == null) {
                    return ave.v0(null, i, false);
                }
                return wueVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                wue wueVar = (wue) this.c;
                if (wueVar == null) {
                    return ave.X.e();
                }
                return wueVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                wue wueVar = (wue) this.c;
                if (wueVar == null) {
                    return ave.R0(str);
                }
                return wueVar.getDrawable(str);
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
                return ave.t0(i);
            case 1:
                if (i == ave.A8) {
                    return -14145495;
                }
                if (i != ave.y8) {
                    if (i == ave.b5) {
                        return -14737633;
                    }
                    if (i == ave.d5) {
                        return -592138;
                    }
                    if (i == ave.l5) {
                        return -8553091;
                    }
                    if (i == ave.tf) {
                        return -16777216;
                    }
                    if (i == ave.wf) {
                        return -1610612736;
                    }
                    if (i == ave.zf || i == ave.Df || i == ave.yf) {
                        return -9539985;
                    }
                    if (i != ave.A6) {
                        int i2 = ave.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == ave.c6) {
                            return 536870911;
                        }
                        if (i != ave.oi && i != ave.ni && i != ave.pi) {
                            if (i == ave.qi) {
                                return 352321535;
                            }
                            if (i != ave.vf && i != i2) {
                                if (i == ave.uf) {
                                    return 780633991;
                                }
                                if (i == ave.U6) {
                                    return -15921907;
                                }
                                j63 j63Var = (j63) this.c;
                                if (j63Var != null) {
                                    return j63Var.h(i);
                                }
                                return ave.v0(null, i, false);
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
                wue wueVar = (wue) this.c;
                if (wueVar == null) {
                    return ave.v0(null, i, false);
                }
                return wueVar.h(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                wue wueVar = (wue) this.c;
                if (wueVar != null) {
                    wueVar.i(i, i2);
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
                wue wueVar = (wue) this.c;
                if (wueVar == null) {
                    return ave.v0(null, i, false);
                }
                return wueVar.j(i);
        }
    }

    public do5() {
        this.a = (byte) 0;
    }

    public do5(j63 j63Var) {
        this.a = (byte) 1;
        this.c = j63Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
