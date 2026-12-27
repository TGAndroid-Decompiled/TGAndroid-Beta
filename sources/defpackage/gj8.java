package defpackage;

import org.telegram.ui.p;
public final class gj8 extends d6 {
    public final p a;

    public gj8(p pVar) {
        this.a = pVar;
    }

    @Override
    public final void b(int i) {
        p pVar = this.a;
        if (i == -1) {
            if (!pVar.T0) {
                pVar.finishFragment();
            }
        } else if (i == 1 && !pVar.T0) {
            if (pVar.y0 != 3) {
                an.x1(pVar.getParentActivity().getCurrentFocus());
            }
            byte b = pVar.y0;
            if (b != 0) {
                int i2 = 0;
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 6) {
                                pVar.O0(false);
                                return;
                            }
                            return;
                        }
                        pVar.i0();
                        return;
                    }
                    pVar.L0();
                    return;
                }
                while (true) {
                    xj9[] xj9VarArr = pVar.h;
                    if (i2 >= xj9VarArr.length) {
                        break;
                    } else if (xj9VarArr[i2].b.f) {
                        pVar.K0 = pVar.I0.shipping_options.get(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                pVar.q0();
                return;
            }
            pVar.R0(true);
            pVar.N0();
        }
    }
}
