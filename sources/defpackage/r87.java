package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class r87 extends ca5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public r87(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof qd2)) {
                    return false;
                }
                return !((qd2) view).getMessageObject().P3();
            case 1:
                return false;
            default:
                if (!(view instanceof qd2)) {
                    return false;
                }
                return !((qd2) view).getMessageObject().P3();
        }
    }

    @Override
    public final void a0(ij2 ij2Var, bf9 bf9Var) {
        switch (this.S) {
            case 1:
                boolean z = j21.a;
                try {
                    super.a0(ij2Var, bf9Var);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    ul.e3(new pa6(this, (byte) 28));
                    return;
                }
            default:
                super.a0(ij2Var, bf9Var);
                return;
        }
    }

    @Override
    public final int j(bf9 bf9Var) {
        switch (this.S) {
            case 2:
                return A0(bf9Var);
            default:
                return super.j(bf9Var);
        }
    }

    @Override
    public final int k(bf9 bf9Var) {
        switch (this.S) {
            case 2:
                return B0(bf9Var);
            default:
                return super.k(bf9Var);
        }
    }

    @Override
    public final int l(bf9 bf9Var) {
        switch (this.S) {
            case 2:
                return C0(bf9Var);
            default:
                return super.l(bf9Var);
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
        c97 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                h38 h38Var = (h38) callback;
                ArrayList arrayList = h38Var.u0;
                int size = (arrayList.size() - 1) - i;
                f97 f97Var = h38Var.v0;
                if (f97Var != null && size >= 0 && size < arrayList.size() && (d = f97Var.d((k97) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = f97Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        c97 c97Var = (c97) f97Var.e.get(i2);
                        if (c97Var != d) {
                            byte b5 = c97Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && c97Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                ga7 ga7Var = (ga7) callback;
                k97 k97Var = (k97) ga7Var.r.f.get(i);
                f97 c = ga7Var.c(k97Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    c97 d2 = c.d(k97Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            c97 c97Var2 = (c97) arrayList2.get(i3);
                            if (c97Var2 != d2) {
                                byte b7 = c97Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && c97Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                kb7 kb7Var = (kb7) callback;
                k97 k97Var2 = (k97) kb7Var.N.get((A() - 1) - i);
                f97 j = kb7Var.j(k97Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    c97 d3 = j.d(k97Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            c97 c97Var3 = (c97) arrayList3.get(i4);
                            if (c97Var3 != d3) {
                                byte b9 = c97Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && c97Var3.d >= b10) {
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
