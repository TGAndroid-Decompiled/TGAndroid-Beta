package defpackage;

import java.util.ArrayList;
public final class qwf implements yjf {
    public final byte a;
    public final Object b;

    public qwf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        CharSequence V;
        kgf kgfVar;
        byte b;
        byte b2 = this.a;
        byte b3 = 24;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((vwf) ((r7g) obj2).d).l(obj);
                return;
            case 1:
                pm.h3(new psf((y1g) obj2, (t8d) obj, (byte) 24));
                return;
            case 2:
                c2g c2gVar = (c2g) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b3 = 12;
                }
                if (c2gVar.a != b3) {
                    c2gVar.a = b3;
                    c2gVar.e0(c2gVar.getParentActivity());
                    c2gVar.k0();
                    aa6 aa6Var = c2gVar.h;
                    if (c2gVar.s != null) {
                        V = rf6.V(null, null, 2131742498, Integer.valueOf(b3));
                    } else {
                        V = rf6.V(null, null, 2131742496, Integer.valueOf(b3));
                    }
                    aa6Var.setText(V);
                    return;
                }
                return;
            case 3:
                n6g n6gVar = (n6g) obj2;
                n6gVar.r = ((ArrayList) obj).size();
                za zaVar = n6gVar.a;
                if (zaVar != null && (kgfVar = zaVar.j3) != null && zaVar.K) {
                    kgfVar.O(true);
                    return;
                }
                return;
            default:
                ybg ybgVar = (ybg) obj2;
                if (((e16) obj) == e16.d && ((b = ybgVar.s) == 2 || b == 3)) {
                    ybgVar.s = (byte) 1;
                }
                ybgVar.h.run();
                return;
        }
    }
}
