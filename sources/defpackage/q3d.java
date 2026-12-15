package defpackage;

import java.util.ArrayList;
public final class q3d implements xmc {
    public final byte a;
    public final Object b;

    public q3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        rjc rjcVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                r3d r3dVar = (r3d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (r3dVar.a != b) {
                    r3dVar.a = b;
                    r3dVar.a0(r3dVar.getParentActivity());
                    r3dVar.e0();
                    fd6 fd6Var = r3dVar.h;
                    if (r3dVar.s != null) {
                        V = hi6.V(null, null, 2131742645, Integer.valueOf(b));
                    } else {
                        V = hi6.V(null, null, 2131742643, Integer.valueOf(b));
                    }
                    fd6Var.setText(V);
                    return;
                }
                return;
            case 1:
                j8d j8dVar = (j8d) obj2;
                j8dVar.r = ((ArrayList) obj).size();
                za zaVar = j8dVar.a;
                if (zaVar != null && (rjcVar = zaVar.h3) != null && zaVar.H) {
                    rjcVar.O(true);
                    return;
                }
                return;
            default:
                vdd vddVar = (vdd) obj2;
                if (((e46) obj) == e46.d && ((b2 = vddVar.s) == 2 || b2 == 3)) {
                    vddVar.s = (byte) 1;
                }
                vddVar.h.run();
                return;
        }
    }
}
