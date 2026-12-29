package defpackage;

import java.util.ArrayList;
public final class nof implements ubf {
    public final byte a;
    public final Object b;

    public nof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        CharSequence V;
        f8f f8fVar;
        byte b;
        byte b2 = this.a;
        byte b3 = 24;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((sof) ((zia) obj2).e).j(obj);
                return;
            case 1:
                nm.h3(new lkf((auf) obj2, (l2d) obj, (byte) 24));
                return;
            case 2:
                euf eufVar = (euf) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b3 = 12;
                }
                if (eufVar.a != b3) {
                    eufVar.a = b3;
                    eufVar.h0(eufVar.getParentActivity());
                    eufVar.l0();
                    od6 od6Var = eufVar.h;
                    if (eufVar.s != null) {
                        V = fj6.V(null, null, 2131742500, Integer.valueOf(b3));
                    } else {
                        V = fj6.V(null, null, 2131742498, Integer.valueOf(b3));
                    }
                    od6Var.setText(V);
                    return;
                }
                return;
            case 3:
                vyf vyfVar = (vyf) obj2;
                vyfVar.r = ((ArrayList) obj).size();
                xa xaVar = vyfVar.a;
                if (xaVar != null && (f8fVar = xaVar.j3) != null && xaVar.K) {
                    f8fVar.O(true);
                    return;
                }
                return;
            default:
                j4g j4gVar = (j4g) obj2;
                if (((p46) obj) == p46.d && ((b = j4gVar.s) == 2 || b == 3)) {
                    j4gVar.s = (byte) 1;
                }
                j4gVar.h.run();
                return;
        }
    }
}
