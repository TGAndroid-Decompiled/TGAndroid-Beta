package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class j97 extends hb5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public j97(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof td2)) {
                    return false;
                }
                return !((td2) view).getMessageObject().P3();
            case 1:
                return false;
            default:
                if (!(view instanceof td2)) {
                    return false;
                }
                return !((td2) view).getMessageObject().P3();
        }
    }

    @Override
    public final void a0(mj2 mj2Var, wf9 wf9Var) {
        switch (this.S) {
            case 1:
                boolean z = o21.a;
                try {
                    super.a0(mj2Var, wf9Var);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    am.f3(new qa7(this, (byte) 0));
                    return;
                }
            default:
                super.a0(mj2Var, wf9Var);
                return;
        }
    }

    @Override
    public final int j(wf9 wf9Var) {
        switch (this.S) {
            case 2:
                return A0(wf9Var);
            default:
                return super.j(wf9Var);
        }
    }

    @Override
    public final int k(wf9 wf9Var) {
        switch (this.S) {
            case 2:
                return B0(wf9Var);
            default:
                return super.k(wf9Var);
        }
    }

    @Override
    public final int l(wf9 wf9Var) {
        switch (this.S) {
            case 2:
                return C0(wf9Var);
            default:
                return super.l(wf9Var);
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
        u97 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                c48 c48Var = (c48) callback;
                ArrayList arrayList = c48Var.u0;
                int size = (arrayList.size() - 1) - i;
                x97 x97Var = c48Var.v0;
                if (x97Var != null && size >= 0 && size < arrayList.size() && (d = x97Var.d((ca7) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = x97Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        u97 u97Var = (u97) x97Var.e.get(i2);
                        if (u97Var != d) {
                            byte b5 = u97Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && u97Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                ya7 ya7Var = (ya7) callback;
                ca7 ca7Var = (ca7) ya7Var.r.f.get(i);
                x97 c = ya7Var.c(ca7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    u97 d2 = c.d(ca7Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            u97 u97Var2 = (u97) arrayList2.get(i3);
                            if (u97Var2 != d2) {
                                byte b7 = u97Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && u97Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                dc7 dc7Var = (dc7) callback;
                ca7 ca7Var2 = (ca7) dc7Var.N.get((A() - 1) - i);
                x97 j = dc7Var.j(ca7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    u97 d3 = j.d(ca7Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            u97 u97Var3 = (u97) arrayList3.get(i4);
                            if (u97Var3 != d3) {
                                byte b9 = u97Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && u97Var3.d >= b10) {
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
