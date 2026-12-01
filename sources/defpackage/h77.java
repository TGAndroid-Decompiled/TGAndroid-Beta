package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class h77 extends t85 {
    public final byte S;
    public final KeyEvent.Callback T;

    public h77(KeyEvent.Callback callback, byte b) {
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
    public final void a0(qi2 qi2Var, vc9 vc9Var) {
        switch (this.S) {
            case 1:
                boolean z = r11.a;
                try {
                    super.a0(qi2Var, vc9Var);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    gl.d3(new ac6(this, (byte) 26));
                    return;
                }
            default:
                super.a0(qi2Var, vc9Var);
                return;
        }
    }

    @Override
    public final int j(vc9 vc9Var) {
        switch (this.S) {
            case 2:
                return A0(vc9Var);
            default:
                return super.j(vc9Var);
        }
    }

    @Override
    public final int k(vc9 vc9Var) {
        switch (this.S) {
            case 2:
                return B0(vc9Var);
            default:
                return super.k(vc9Var);
        }
    }

    @Override
    public final int l(vc9 vc9Var) {
        switch (this.S) {
            case 2:
                return C0(vc9Var);
            default:
                return super.l(vc9Var);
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
        s77 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                c18 c18Var = (c18) callback;
                ArrayList arrayList = c18Var.u0;
                int size = (arrayList.size() - 1) - i;
                v77 v77Var = c18Var.v0;
                if (v77Var != null && size >= 0 && size < arrayList.size() && (d = v77Var.d((a87) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = v77Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        s77 s77Var = (s77) v77Var.e.get(i2);
                        if (s77Var != d) {
                            byte b5 = s77Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && s77Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                w87 w87Var = (w87) callback;
                a87 a87Var = (a87) w87Var.r.f.get(i);
                v77 c = w87Var.c(a87Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    s77 d2 = c.d(a87Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            s77 s77Var2 = (s77) arrayList2.get(i3);
                            if (s77Var2 != d2) {
                                byte b7 = s77Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && s77Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                aa7 aa7Var = (aa7) callback;
                a87 a87Var2 = (a87) aa7Var.N.get((A() - 1) - i);
                v77 j = aa7Var.j(a87Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    s77 d3 = j.d(a87Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            s77 s77Var3 = (s77) arrayList3.get(i4);
                            if (s77Var3 != d3) {
                                byte b9 = s77Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && s77Var3.d >= b10) {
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
