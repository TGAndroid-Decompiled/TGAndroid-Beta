package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class ea7 extends od5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public ea7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof od2)) {
                    return false;
                }
                return !((od2) view).getMessageObject().b4();
            case 1:
                return false;
            default:
                if (!(view instanceof od2)) {
                    return false;
                }
                return !((od2) view).getMessageObject().b4();
        }
    }

    @Override
    public final void a0(ij2 ij2Var, hg9 hg9Var) {
        switch (this.S) {
            case 1:
                boolean z = y21.a;
                try {
                    super.a0(ij2Var, hg9Var);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    nm.h3(new av6(this, (byte) 9));
                    return;
                }
            default:
                super.a0(ij2Var, hg9Var);
                return;
        }
    }

    @Override
    public final int j(hg9 hg9Var) {
        switch (this.S) {
            case 2:
                return A0(hg9Var);
            default:
                return super.j(hg9Var);
        }
    }

    @Override
    public final int k(hg9 hg9Var) {
        switch (this.S) {
            case 2:
                return B0(hg9Var);
            default:
                return super.k(hg9Var);
        }
    }

    @Override
    public final int l(hg9 hg9Var) {
        switch (this.S) {
            case 2:
                return C0(hg9Var);
            default:
                return super.l(hg9Var);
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
        oa7 e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                q58 q58Var = (q58) callback;
                ArrayList arrayList = q58Var.x0;
                int size = (arrayList.size() - 1) - i;
                ra7 ra7Var = q58Var.y0;
                if (ra7Var != null && size >= 0 && size < arrayList.size() && (e = ra7Var.e((xa7) arrayList.get(size))) != null && e.a != e.b && (b = e.c) == e.d && b != 0) {
                    int size2 = ra7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        oa7 oa7Var = (oa7) ra7Var.e.get(i2);
                        if (oa7Var != e) {
                            byte b5 = oa7Var.c;
                            byte b6 = e.c;
                            if (b5 <= b6 && oa7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                qb7 qb7Var = (qb7) callback;
                xa7 xa7Var = (xa7) qb7Var.r.f.get(i);
                ra7 c = qb7Var.c(xa7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    oa7 e2 = c.e(xa7Var);
                    if (e2.a != e2.b && (b2 = e2.c) == e2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            oa7 oa7Var2 = (oa7) arrayList2.get(i3);
                            if (oa7Var2 != e2) {
                                byte b7 = oa7Var2.c;
                                byte b8 = e2.c;
                                if (b7 <= b8 && oa7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                vc7 vc7Var = (vc7) callback;
                xa7 xa7Var2 = (xa7) vc7Var.Q.get((A() - 1) - i);
                ra7 j = vc7Var.j(xa7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    oa7 e3 = j.e(xa7Var2);
                    if (e3.a != e3.b && (b3 = e3.c) == e3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            oa7 oa7Var3 = (oa7) arrayList3.get(i4);
                            if (oa7Var3 != e3) {
                                byte b9 = oa7Var3.c;
                                byte b10 = e3.c;
                                if (b9 <= b10 && oa7Var3.d >= b10) {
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
