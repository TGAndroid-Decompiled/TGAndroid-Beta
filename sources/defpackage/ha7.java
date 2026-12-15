package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class ha7 extends bc5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public ha7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof yd2)) {
                    return false;
                }
                return !((yd2) view).getMessageObject().Q3();
            case 1:
                return false;
            default:
                if (!(view instanceof yd2)) {
                    return false;
                }
                return !((yd2) view).getMessageObject().Q3();
        }
    }

    @Override
    public final void a0(yj2 yj2Var, bh9 bh9Var) {
        switch (this.S) {
            case 1:
                boolean z = o21.a;
                try {
                    super.a0(yj2Var, bh9Var);
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    bm.f3(new ca7(this, (byte) 1));
                    return;
                }
            default:
                super.a0(yj2Var, bh9Var);
                return;
        }
    }

    @Override
    public final int j(bh9 bh9Var) {
        switch (this.S) {
            case 2:
                return A0(bh9Var);
            default:
                return super.j(bh9Var);
        }
    }

    @Override
    public final int k(bh9 bh9Var) {
        switch (this.S) {
            case 2:
                return B0(bh9Var);
            default:
                return super.k(bh9Var);
        }
    }

    @Override
    public final int l(bh9 bh9Var) {
        switch (this.S) {
            case 2:
                return C0(bh9Var);
            default:
                return super.l(bh9Var);
        }
    }

    @Override
    public final boolean x0() {
        switch (this.S) {
            case 0:
                return false;
            case 1:
            default:
                return super.x0();
            case 2:
                return true;
        }
    }

    @Override
    public final boolean z1(int i) {
        sa7 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                i58 i58Var = (i58) callback;
                ArrayList arrayList = i58Var.u0;
                int size = (arrayList.size() - 1) - i;
                va7 va7Var = i58Var.v0;
                if (va7Var != null && size >= 0 && size < arrayList.size() && (d = va7Var.d((ab7) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = va7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        sa7 sa7Var = (sa7) va7Var.e.get(i2);
                        if (sa7Var != d) {
                            byte b5 = sa7Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && sa7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                wb7 wb7Var = (wb7) callback;
                ab7 ab7Var = (ab7) wb7Var.r.f.get(i);
                va7 c = wb7Var.c(ab7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    sa7 d2 = c.d(ab7Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            sa7 sa7Var2 = (sa7) arrayList2.get(i3);
                            if (sa7Var2 != d2) {
                                byte b7 = sa7Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && sa7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                bd7 bd7Var = (bd7) callback;
                ab7 ab7Var2 = (ab7) bd7Var.N.get((A() - 1) - i);
                va7 j = bd7Var.j(ab7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    sa7 d3 = j.d(ab7Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            sa7 sa7Var3 = (sa7) arrayList3.get(i4);
                            if (sa7Var3 != d3) {
                                byte b9 = sa7Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && sa7Var3.d >= b10) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
        }
    }
}
