package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class ka7 extends ec5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public ka7(KeyEvent.Callback callback, byte b) {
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
    public final void a0(yj2 yj2Var, eh9 eh9Var) {
        switch (this.S) {
            case 1:
                boolean z = o21.a;
                try {
                    super.a0(yj2Var, eh9Var);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    bm.f3(new da7(this, (byte) 2));
                    return;
                }
            default:
                super.a0(yj2Var, eh9Var);
                return;
        }
    }

    @Override
    public final int j(eh9 eh9Var) {
        switch (this.S) {
            case 2:
                return A0(eh9Var);
            default:
                return super.j(eh9Var);
        }
    }

    @Override
    public final int k(eh9 eh9Var) {
        switch (this.S) {
            case 2:
                return B0(eh9Var);
            default:
                return super.k(eh9Var);
        }
    }

    @Override
    public final int l(eh9 eh9Var) {
        switch (this.S) {
            case 2:
                return C0(eh9Var);
            default:
                return super.l(eh9Var);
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
        va7 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                l58 l58Var = (l58) callback;
                ArrayList arrayList = l58Var.u0;
                int size = (arrayList.size() - 1) - i;
                ya7 ya7Var = l58Var.v0;
                if (ya7Var != null && size >= 0 && size < arrayList.size() && (d = ya7Var.d((db7) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = ya7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        va7 va7Var = (va7) ya7Var.e.get(i2);
                        if (va7Var != d) {
                            byte b5 = va7Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && va7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                zb7 zb7Var = (zb7) callback;
                db7 db7Var = (db7) zb7Var.r.f.get(i);
                ya7 c = zb7Var.c(db7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    va7 d2 = c.d(db7Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            va7 va7Var2 = (va7) arrayList2.get(i3);
                            if (va7Var2 != d2) {
                                byte b7 = va7Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && va7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                ed7 ed7Var = (ed7) callback;
                db7 db7Var2 = (db7) ed7Var.N.get((A() - 1) - i);
                ya7 j = ed7Var.j(db7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    va7 d3 = j.d(db7Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            va7 va7Var3 = (va7) arrayList3.get(i4);
                            if (va7Var3 != d3) {
                                byte b9 = va7Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && va7Var3.d >= b10) {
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
