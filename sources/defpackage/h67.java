package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class h67 extends v75 {
    public final byte S;
    public final KeyEvent.Callback T;

    public h67(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof fc2)) {
                    return false;
                }
                return !((fc2) view).getMessageObject().O3();
            case 1:
                return false;
            default:
                if (!(view instanceof fc2)) {
                    return false;
                }
                return !((fc2) view).getMessageObject().O3();
        }
    }

    @Override
    public final void a0(xh2 xh2Var, rb9 rb9Var) {
        switch (this.S) {
            case 1:
                boolean z = g11.a;
                try {
                    super.a0(xh2Var, rb9Var);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    hl.d3(new hb6(this, (byte) 25));
                    return;
                }
            default:
                super.a0(xh2Var, rb9Var);
                return;
        }
    }

    @Override
    public final int j(rb9 rb9Var) {
        switch (this.S) {
            case 2:
                return A0(rb9Var);
            default:
                return super.j(rb9Var);
        }
    }

    @Override
    public final int k(rb9 rb9Var) {
        switch (this.S) {
            case 2:
                return B0(rb9Var);
            default:
                return super.k(rb9Var);
        }
    }

    @Override
    public final int l(rb9 rb9Var) {
        switch (this.S) {
            case 2:
                return C0(rb9Var);
            default:
                return super.l(rb9Var);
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
        s67 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                yz7 yz7Var = (yz7) callback;
                ArrayList arrayList = yz7Var.u0;
                int size = (arrayList.size() - 1) - i;
                v67 v67Var = yz7Var.v0;
                if (v67Var != null && size >= 0 && size < arrayList.size() && (d = v67Var.d((a77) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = v67Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        s67 s67Var = (s67) v67Var.e.get(i2);
                        if (s67Var != d) {
                            byte b5 = s67Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && s67Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                v77 v77Var = (v77) callback;
                a77 a77Var = (a77) v77Var.r.f.get(i);
                v67 c = v77Var.c(a77Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    s67 d2 = c.d(a77Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            s67 s67Var2 = (s67) arrayList2.get(i3);
                            if (s67Var2 != d2) {
                                byte b7 = s67Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && s67Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                z87 z87Var = (z87) callback;
                a77 a77Var2 = (a77) z87Var.N.get((A() - 1) - i);
                v67 j = z87Var.j(a77Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    s67 d3 = j.d(a77Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            s67 s67Var3 = (s67) arrayList3.get(i4);
                            if (s67Var3 != d3) {
                                byte b9 = s67Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && s67Var3.d >= b10) {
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
