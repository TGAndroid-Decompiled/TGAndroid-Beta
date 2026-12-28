package defpackage;

import java.util.ArrayList;
public final class tkf implements d8f {
    public final byte a;
    public final Object b;

    public tkf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        o4f o4fVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ((ykf) ((fha) obj2).e).j(obj);
                return;
            case 1:
                nm.h3(new qkf((hqf) obj2, (rzc) obj, (byte) 17));
                return;
            case 2:
                lqf lqfVar = (lqf) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (lqfVar.a != b) {
                    lqfVar.a = b;
                    lqfVar.h0(lqfVar.getParentActivity());
                    lqfVar.l0();
                    kd6 kd6Var = lqfVar.h;
                    if (lqfVar.s != null) {
                        V = ki6.V(null, null, 2131742535, Integer.valueOf(b));
                    } else {
                        V = ki6.V(null, null, 2131742533, Integer.valueOf(b));
                    }
                    kd6Var.setText(V);
                    return;
                }
                return;
            case 3:
                yuf yufVar = (yuf) obj2;
                yufVar.r = ((ArrayList) obj).size();
                xa xaVar = yufVar.a;
                if (xaVar != null && (o4fVar = xaVar.j3) != null && xaVar.K) {
                    o4fVar.O(true);
                    return;
                }
                return;
            default:
                o0g o0gVar = (o0g) obj2;
                if (((o46) obj) == o46.d && ((b2 = o0gVar.s) == 2 || b2 == 3)) {
                    o0gVar.s = (byte) 1;
                }
                o0gVar.h.run();
                return;
        }
    }
}
