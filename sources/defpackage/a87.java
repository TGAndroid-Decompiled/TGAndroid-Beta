package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class a87 extends n95 {
    public final byte S;
    public final KeyEvent.Callback T;

    public a87(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof ld2)) {
                    return false;
                }
                return !((ld2) view).getMessageObject().O3();
            case 1:
                return false;
            default:
                if (!(view instanceof ld2)) {
                    return false;
                }
                return !((ld2) view).getMessageObject().O3();
        }
    }

    @Override
    public final void a0(dj2 dj2Var, md9 md9Var) {
        switch (this.S) {
            case 1:
                boolean z = d21.a;
                try {
                    super.a0(dj2Var, md9Var);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    ol.d3(new qc6(this, (byte) 27));
                    return;
                }
            default:
                super.a0(dj2Var, md9Var);
                return;
        }
    }

    @Override
    public final int j(md9 md9Var) {
        switch (this.S) {
            case 2:
                return A0(md9Var);
            default:
                return super.j(md9Var);
        }
    }

    @Override
    public final int k(md9 md9Var) {
        switch (this.S) {
            case 2:
                return B0(md9Var);
            default:
                return super.k(md9Var);
        }
    }

    @Override
    public final int l(md9 md9Var) {
        switch (this.S) {
            case 2:
                return C0(md9Var);
            default:
                return super.l(md9Var);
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
        l87 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                t18 t18Var = (t18) callback;
                ArrayList arrayList = t18Var.u0;
                int size = (arrayList.size() - 1) - i;
                o87 o87Var = t18Var.v0;
                if (o87Var != null && size >= 0 && size < arrayList.size() && (d = o87Var.d((t87) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = o87Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        l87 l87Var = (l87) o87Var.e.get(i2);
                        if (l87Var != d) {
                            byte b5 = l87Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && l87Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                p97 p97Var = (p97) callback;
                t87 t87Var = (t87) p97Var.r.f.get(i);
                o87 c = p97Var.c(t87Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    l87 d2 = c.d(t87Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            l87 l87Var2 = (l87) arrayList2.get(i3);
                            if (l87Var2 != d2) {
                                byte b7 = l87Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && l87Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                ta7 ta7Var = (ta7) callback;
                t87 t87Var2 = (t87) ta7Var.N.get((A() - 1) - i);
                o87 j = ta7Var.j(t87Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    l87 d3 = j.d(t87Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            l87 l87Var3 = (l87) arrayList3.get(i4);
                            if (l87Var3 != d3) {
                                byte b9 = l87Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && l87Var3.d >= b10) {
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
