package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class ch7 extends sh5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public ch7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof wf2)) {
                    return false;
                }
                return !((wf2) view).getMessageObject().a4();
            case 1:
                return false;
            default:
                if (!(view instanceof wf2)) {
                    return false;
                }
                return !((wf2) view).getMessageObject().a4();
        }
    }

    @Override
    public final void a0(vl2 vl2Var, mp9 mp9Var) {
        switch (this.S) {
            case 1:
                boolean z = a41.a;
                try {
                    super.a0(vl2Var, mp9Var);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    an.h3(new c57(this, (byte) 7));
                    return;
                }
            default:
                super.a0(vl2Var, mp9Var);
                return;
        }
    }

    @Override
    public final int j(mp9 mp9Var) {
        switch (this.S) {
            case 2:
                return A0(mp9Var);
            default:
                return super.j(mp9Var);
        }
    }

    @Override
    public final int k(mp9 mp9Var) {
        switch (this.S) {
            case 2:
                return B0(mp9Var);
            default:
                return super.k(mp9Var);
        }
    }

    @Override
    public final int l(mp9 mp9Var) {
        switch (this.S) {
            case 2:
                return C0(mp9Var);
            default:
                return super.l(mp9Var);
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
        nh7 e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                kd8 kd8Var = (kd8) callback;
                ArrayList arrayList = kd8Var.x0;
                int size = (arrayList.size() - 1) - i;
                qh7 qh7Var = kd8Var.y0;
                if (qh7Var != null && size >= 0 && size < arrayList.size() && (e = qh7Var.e((vh7) arrayList.get(size))) != null && e.a != e.b && (b = e.c) == e.d && b != 0) {
                    int size2 = qh7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        nh7 nh7Var = (nh7) qh7Var.e.get(i2);
                        if (nh7Var != e) {
                            byte b5 = nh7Var.c;
                            byte b6 = e.c;
                            if (b5 <= b6 && nh7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                ri7 ri7Var = (ri7) callback;
                vh7 vh7Var = (vh7) ri7Var.r.f.get(i);
                qh7 c = ri7Var.c(vh7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    nh7 e2 = c.e(vh7Var);
                    if (e2.a != e2.b && (b2 = e2.c) == e2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            nh7 nh7Var2 = (nh7) arrayList2.get(i3);
                            if (nh7Var2 != e2) {
                                byte b7 = nh7Var2.c;
                                byte b8 = e2.c;
                                if (b7 <= b8 && nh7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                vj7 vj7Var = (vj7) callback;
                vh7 vh7Var2 = (vh7) vj7Var.Q.get((A() - 1) - i);
                qh7 j = vj7Var.j(vh7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    nh7 e3 = j.e(vh7Var2);
                    if (e3.a != e3.b && (b3 = e3.c) == e3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            nh7 nh7Var3 = (nh7) arrayList3.get(i4);
                            if (nh7Var3 != e3) {
                                byte b9 = nh7Var3.c;
                                byte b10 = e3.c;
                                if (b9 <= b10 && nh7Var3.d >= b10) {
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
