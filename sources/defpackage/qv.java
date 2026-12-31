package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class qv extends wa5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public qv(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                return false;
            case 1:
                if (!(view instanceof hc2)) {
                    return false;
                }
                return !((hc2) view).getMessageObject().c4();
            case 2:
                return false;
            default:
                if (!(view instanceof hc2)) {
                    return false;
                }
                return !((hc2) view).getMessageObject().c4();
        }
    }

    @Override
    public final void a0(xh2 xh2Var, oc9 oc9Var) {
        switch (this.S) {
            case 2:
                boolean z = n21.a;
                try {
                    super.a0(xh2Var, oc9Var);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    pm.h3(new pt6(this, (byte) 8));
                    return;
                }
            default:
                super.a0(xh2Var, oc9Var);
                return;
        }
    }

    @Override
    public final int j(oc9 oc9Var) {
        switch (this.S) {
            case 3:
                return A0(oc9Var);
            default:
                return super.j(oc9Var);
        }
    }

    @Override
    public final int k(oc9 oc9Var) {
        switch (this.S) {
            case 3:
                return B0(oc9Var);
            default:
                return super.k(oc9Var);
        }
    }

    @Override
    public final int l(oc9 oc9Var) {
        switch (this.S) {
            case 3:
                return C0(oc9Var);
            default:
                return super.l(oc9Var);
        }
    }

    @Override
    public final boolean x0() {
        switch (this.S) {
            case 0:
            case 1:
                return false;
            case 2:
            default:
                return super.x0();
            case 3:
                return true;
        }
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        r77 e;
        byte b2;
        byte b3;
        byte b4;
        byte b5 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b5) {
            case 0:
                uv uvVar = (uv) callback;
                ArrayList<wjc> arrayList = uvVar.s.items;
                tv tvVar = uvVar.w;
                r77 r77Var = (r77) tvVar.b.get(arrayList.get((arrayList.size() - i) - 1));
                if (r77Var.a != r77Var.b && (b = r77Var.c) == r77Var.d && b != 0) {
                    int size = tvVar.a.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        r77 r77Var2 = (r77) tvVar.a.get(i2);
                        if (r77Var2 != r77Var) {
                            byte b6 = r77Var2.c;
                            byte b7 = r77Var.c;
                            if (b6 <= b7 && r77Var2.d >= b7) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                y28 y28Var = (y28) callback;
                ArrayList arrayList2 = y28Var.x0;
                int size2 = (arrayList2.size() - 1) - i;
                u77 u77Var = y28Var.y0;
                if (u77Var != null && size2 >= 0 && size2 < arrayList2.size() && (e = u77Var.e((z77) arrayList2.get(size2))) != null && e.a != e.b && (b2 = e.c) == e.d && b2 != 0) {
                    int size3 = u77Var.e.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        r77 r77Var3 = (r77) u77Var.e.get(i3);
                        if (r77Var3 != e) {
                            byte b8 = r77Var3.c;
                            byte b9 = e.c;
                            if (b8 <= b9 && r77Var3.d >= b9) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 2:
                s87 s87Var = (s87) callback;
                z77 z77Var = (z77) s87Var.r.f.get(i);
                u77 c = s87Var.c(z77Var);
                if (c != null) {
                    ArrayList arrayList3 = c.e;
                    r77 e2 = c.e(z77Var);
                    if (e2.a != e2.b && (b3 = e2.c) == e2.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            r77 r77Var4 = (r77) arrayList3.get(i4);
                            if (r77Var4 != e2) {
                                byte b10 = r77Var4.c;
                                byte b11 = e2.c;
                                if (b10 <= b11 && r77Var4.d >= b11) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                w97 w97Var = (w97) callback;
                z77 z77Var2 = (z77) w97Var.Q.get((A() - 1) - i);
                u77 j = w97Var.j(z77Var2);
                if (j != null) {
                    ArrayList arrayList4 = j.e;
                    r77 e3 = j.e(z77Var2);
                    if (e3.a != e3.b && (b4 = e3.c) == e3.d && b4 != 0) {
                        int size5 = arrayList4.size();
                        for (int i5 = 0; i5 < size5; i5++) {
                            r77 r77Var5 = (r77) arrayList4.get(i5);
                            if (r77Var5 != e3) {
                                byte b12 = r77Var5.c;
                                byte b13 = e3.c;
                                if (b12 <= b13 && r77Var5.d >= b13) {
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
