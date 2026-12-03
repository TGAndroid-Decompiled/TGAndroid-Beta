package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class b87 extends o95 {
    public final byte S;
    public final KeyEvent.Callback T;

    public b87(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof md2)) {
                    return false;
                }
                return !((md2) view).getMessageObject().P3();
            case 1:
                return false;
            default:
                if (!(view instanceof md2)) {
                    return false;
                }
                return !((md2) view).getMessageObject().P3();
        }
    }

    @Override
    public final void a0(ej2 ej2Var, md9 md9Var) {
        switch (this.S) {
            case 1:
                boolean z = e21.a;
                try {
                    super.a0(ej2Var, md9Var);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    pl.e3(new rc6(this, (byte) 27));
                    return;
                }
            default:
                super.a0(ej2Var, md9Var);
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
        m87 d;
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
                p87 p87Var = t18Var.v0;
                if (p87Var != null && size >= 0 && size < arrayList.size() && (d = p87Var.d((u87) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = p87Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        m87 m87Var = (m87) p87Var.e.get(i2);
                        if (m87Var != d) {
                            byte b5 = m87Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && m87Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                q97 q97Var = (q97) callback;
                u87 u87Var = (u87) q97Var.r.f.get(i);
                p87 c = q97Var.c(u87Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    m87 d2 = c.d(u87Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            m87 m87Var2 = (m87) arrayList2.get(i3);
                            if (m87Var2 != d2) {
                                byte b7 = m87Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && m87Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                ua7 ua7Var = (ua7) callback;
                u87 u87Var2 = (u87) ua7Var.N.get((A() - 1) - i);
                p87 j = ua7Var.j(u87Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    m87 d3 = j.d(u87Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            m87 m87Var3 = (m87) arrayList3.get(i4);
                            if (m87Var3 != d3) {
                                byte b9 = m87Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && m87Var3.d >= b10) {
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
