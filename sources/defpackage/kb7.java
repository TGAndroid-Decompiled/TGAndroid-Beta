package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class kb7 extends qd5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public kb7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof pd2)) {
                    return false;
                }
                return !((pd2) view).getMessageObject().c4();
            case 1:
                return false;
            default:
                if (!(view instanceof pd2)) {
                    return false;
                }
                return !((pd2) view).getMessageObject().c4();
        }
    }

    @Override
    public final void a0(jj2 jj2Var, zh9 zh9Var) {
        switch (this.S) {
            case 1:
                boolean z = z21.a;
                try {
                    super.a0(jj2Var, zh9Var);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    nm.h3(new yv6(this, (byte) 11));
                    return;
                }
            default:
                super.a0(jj2Var, zh9Var);
                return;
        }
    }

    @Override
    public final int j(zh9 zh9Var) {
        switch (this.S) {
            case 2:
                return A0(zh9Var);
            default:
                return super.j(zh9Var);
        }
    }

    @Override
    public final int k(zh9 zh9Var) {
        switch (this.S) {
            case 2:
                return B0(zh9Var);
            default:
                return super.k(zh9Var);
        }
    }

    @Override
    public final int l(zh9 zh9Var) {
        switch (this.S) {
            case 2:
                return C0(zh9Var);
            default:
                return super.l(zh9Var);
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
        ub7 e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                i78 i78Var = (i78) callback;
                ArrayList arrayList = i78Var.x0;
                int size = (arrayList.size() - 1) - i;
                xb7 xb7Var = i78Var.y0;
                if (xb7Var != null && size >= 0 && size < arrayList.size() && (e = xb7Var.e((dc7) arrayList.get(size))) != null && e.a != e.b && (b = e.c) == e.d && b != 0) {
                    int size2 = xb7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ub7 ub7Var = (ub7) xb7Var.e.get(i2);
                        if (ub7Var != e) {
                            byte b5 = ub7Var.c;
                            byte b6 = e.c;
                            if (b5 <= b6 && ub7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                wc7 wc7Var = (wc7) callback;
                dc7 dc7Var = (dc7) wc7Var.r.f.get(i);
                xb7 c = wc7Var.c(dc7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    ub7 e2 = c.e(dc7Var);
                    if (e2.a != e2.b && (b2 = e2.c) == e2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            ub7 ub7Var2 = (ub7) arrayList2.get(i3);
                            if (ub7Var2 != e2) {
                                byte b7 = ub7Var2.c;
                                byte b8 = e2.c;
                                if (b7 <= b8 && ub7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                be7 be7Var = (be7) callback;
                dc7 dc7Var2 = (dc7) be7Var.Q.get((A() - 1) - i);
                xb7 j = be7Var.j(dc7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    ub7 e3 = j.e(dc7Var2);
                    if (e3.a != e3.b && (b3 = e3.c) == e3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            ub7 ub7Var3 = (ub7) arrayList3.get(i4);
                            if (ub7Var3 != e3) {
                                byte b9 = ub7Var3.c;
                                byte b10 = e3.c;
                                if (b9 <= b10 && ub7Var3.d >= b10) {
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
