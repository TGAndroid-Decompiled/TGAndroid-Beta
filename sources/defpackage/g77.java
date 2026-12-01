package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class g77 extends s85 {
    public final byte S;
    public final KeyEvent.Callback T;

    public g77(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof yc2)) {
                    return false;
                }
                return !((yc2) view).getMessageObject().O3();
            case 1:
                return false;
            default:
                if (!(view instanceof yc2)) {
                    return false;
                }
                return !((yc2) view).getMessageObject().O3();
        }
    }

    @Override
    public final void a0(qi2 qi2Var, sc9 sc9Var) {
        switch (this.S) {
            case 1:
                boolean z = r11.a;
                try {
                    super.a0(qi2Var, sc9Var);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    gl.d3(new f96(this, (byte) 28));
                    return;
                }
            default:
                super.a0(qi2Var, sc9Var);
                return;
        }
    }

    @Override
    public final int j(sc9 sc9Var) {
        switch (this.S) {
            case 2:
                return A0(sc9Var);
            default:
                return super.j(sc9Var);
        }
    }

    @Override
    public final int k(sc9 sc9Var) {
        switch (this.S) {
            case 2:
                return B0(sc9Var);
            default:
                return super.k(sc9Var);
        }
    }

    @Override
    public final int l(sc9 sc9Var) {
        switch (this.S) {
            case 2:
                return C0(sc9Var);
            default:
                return super.l(sc9Var);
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
        r77 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                z08 z08Var = (z08) callback;
                ArrayList arrayList = z08Var.u0;
                int size = (arrayList.size() - 1) - i;
                u77 u77Var = z08Var.v0;
                if (u77Var != null && size >= 0 && size < arrayList.size() && (d = u77Var.d((z77) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = u77Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        r77 r77Var = (r77) u77Var.e.get(i2);
                        if (r77Var != d) {
                            byte b5 = r77Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && r77Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                v87 v87Var = (v87) callback;
                z77 z77Var = (z77) v87Var.r.f.get(i);
                u77 c = v87Var.c(z77Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    r77 d2 = c.d(z77Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            r77 r77Var2 = (r77) arrayList2.get(i3);
                            if (r77Var2 != d2) {
                                byte b7 = r77Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && r77Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                z97 z97Var = (z97) callback;
                z77 z77Var2 = (z77) z97Var.N.get((A() - 1) - i);
                u77 j = z97Var.j(z77Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    r77 d3 = j.d(z77Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            r77 r77Var3 = (r77) arrayList3.get(i4);
                            if (r77Var3 != d3) {
                                byte b9 = r77Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && r77Var3.d >= b10) {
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
