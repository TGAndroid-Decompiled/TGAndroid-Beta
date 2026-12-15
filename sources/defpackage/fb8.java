package defpackage;

import org.telegram.ui.p;
public final class fb8 extends d6 {
    public final p a;

    public fb8(p pVar) {
        this.a = pVar;
    }

    @Override
    public final void b(int i) {
        p pVar = this.a;
        if (i == -1) {
            if (!pVar.Q0) {
                pVar.finishFragment();
            }
        } else if (i == 1 && !pVar.Q0) {
            if (pVar.v0 != 3) {
                bm.w1(pVar.getParentActivity().getCurrentFocus());
            }
            byte b = pVar.v0;
            if (b != 0) {
                int i2 = 0;
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 6) {
                                pVar.H0(false);
                                return;
                            }
                            return;
                        }
                        pVar.b0();
                        return;
                    }
                    pVar.E0();
                    return;
                }
                while (true) {
                    lb9[] lb9VarArr = pVar.h;
                    if (i2 >= lb9VarArr.length) {
                        break;
                    } else if (lb9VarArr[i2].b.f) {
                        pVar.H0 = pVar.F0.shipping_options.get(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                pVar.j0();
                return;
            }
            pVar.K0(true);
            pVar.G0();
        }
    }
}
