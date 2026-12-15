package defpackage;

import java.util.ArrayList;
public final class s3d implements zmc {
    public final byte a;
    public final Object b;

    public s3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        tjc tjcVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                t3d t3dVar = (t3d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (t3dVar.a != b) {
                    t3dVar.a = b;
                    t3dVar.a0(t3dVar.getParentActivity());
                    t3dVar.e0();
                    gd6 gd6Var = t3dVar.h;
                    if (t3dVar.s != null) {
                        V = ii6.V(null, null, 2131742645, Integer.valueOf(b));
                    } else {
                        V = ii6.V(null, null, 2131742643, Integer.valueOf(b));
                    }
                    gd6Var.setText(V);
                    return;
                }
                return;
            case 1:
                m8d m8dVar = (m8d) obj2;
                m8dVar.r = ((ArrayList) obj).size();
                za zaVar = m8dVar.a;
                if (zaVar != null && (tjcVar = zaVar.h3) != null && zaVar.H) {
                    tjcVar.O(true);
                    return;
                }
                return;
            default:
                xdd xddVar = (xdd) obj2;
                if (((f46) obj) == f46.d && ((b2 = xddVar.s) == 2 || b2 == 3)) {
                    xddVar.s = (byte) 1;
                }
                xddVar.h.run();
                return;
        }
    }
}
