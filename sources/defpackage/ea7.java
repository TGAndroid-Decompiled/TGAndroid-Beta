package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class ea7 extends zb5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public ea7(KeyEvent.Callback callback, byte b) {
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
    public final void a0(yj2 yj2Var, yg9 yg9Var) {
        switch (this.S) {
            case 1:
                boolean z = o21.a;
                try {
                    super.a0(yj2Var, yg9Var);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    bm.f3(new z97(this, (byte) 1));
                    return;
                }
            default:
                super.a0(yj2Var, yg9Var);
                return;
        }
    }

    @Override
    public final int j(yg9 yg9Var) {
        switch (this.S) {
            case 2:
                return A0(yg9Var);
            default:
                return super.j(yg9Var);
        }
    }

    @Override
    public final int k(yg9 yg9Var) {
        switch (this.S) {
            case 2:
                return B0(yg9Var);
            default:
                return super.k(yg9Var);
        }
    }

    @Override
    public final int l(yg9 yg9Var) {
        switch (this.S) {
            case 2:
                return C0(yg9Var);
            default:
                return super.l(yg9Var);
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
        pa7 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                f58 f58Var = (f58) callback;
                ArrayList arrayList = f58Var.u0;
                int size = (arrayList.size() - 1) - i;
                sa7 sa7Var = f58Var.v0;
                if (sa7Var != null && size >= 0 && size < arrayList.size() && (d = sa7Var.d((xa7) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = sa7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        pa7 pa7Var = (pa7) sa7Var.e.get(i2);
                        if (pa7Var != d) {
                            byte b5 = pa7Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && pa7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                sb7 sb7Var = (sb7) callback;
                xa7 xa7Var = (xa7) sb7Var.r.f.get(i);
                sa7 c = sb7Var.c(xa7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    pa7 d2 = c.d(xa7Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            pa7 pa7Var2 = (pa7) arrayList2.get(i3);
                            if (pa7Var2 != d2) {
                                byte b7 = pa7Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && pa7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                yc7 yc7Var = (yc7) callback;
                xa7 xa7Var2 = (xa7) yc7Var.N.get((A() - 1) - i);
                sa7 j = yc7Var.j(xa7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    pa7 d3 = j.d(xa7Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            pa7 pa7Var3 = (pa7) arrayList3.get(i4);
                            if (pa7Var3 != d3) {
                                byte b9 = pa7Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && pa7Var3.d >= b10) {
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
