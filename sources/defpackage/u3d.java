package defpackage;

import java.util.ArrayList;
public final class u3d implements cnc {
    public final byte a;
    public final Object b;

    public u3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        vjc vjcVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                v3d v3dVar = (v3d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (v3dVar.a != b) {
                    v3dVar.a = b;
                    v3dVar.a0(v3dVar.getParentActivity());
                    v3dVar.e0();
                    id6 id6Var = v3dVar.h;
                    if (v3dVar.s != null) {
                        V = ki6.V(null, null, 2131742645, Integer.valueOf(b));
                    } else {
                        V = ki6.V(null, null, 2131742643, Integer.valueOf(b));
                    }
                    id6Var.setText(V);
                    return;
                }
                return;
            case 1:
                o8d o8dVar = (o8d) obj2;
                o8dVar.r = ((ArrayList) obj).size();
                za zaVar = o8dVar.a;
                if (zaVar != null && (vjcVar = zaVar.h3) != null && zaVar.H) {
                    vjcVar.O(true);
                    return;
                }
                return;
            default:
                zdd zddVar = (zdd) obj2;
                if (((h46) obj) == h46.d && ((b2 = zddVar.s) == 2 || b2 == 3)) {
                    zddVar.s = (byte) 1;
                }
                zddVar.h.run();
                return;
        }
    }
}
