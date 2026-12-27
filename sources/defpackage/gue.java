package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gue implements qhe {
    public final byte a;
    public final Object b;

    public gue(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        wde wdeVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ((lue) ((t5f) obj2).e).n(obj);
                return;
            case 1:
                an.h3(new lse((uze) obj2, (TLRPC.UserFull) obj, (byte) 20));
                return;
            case 2:
                yze yzeVar = (yze) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (yzeVar.a != b) {
                    yzeVar.a = b;
                    yzeVar.h0(yzeVar.getParentActivity());
                    yzeVar.l0();
                    pj6 pj6Var = yzeVar.h;
                    if (yzeVar.s != null) {
                        V = qo6.V(null, null, 2131742535, Integer.valueOf(b));
                    } else {
                        V = qo6.V(null, null, 2131742533, Integer.valueOf(b));
                    }
                    pj6Var.setText(V);
                    return;
                }
                return;
            case 3:
                q4f q4fVar = (q4f) obj2;
                q4fVar.r = ((ArrayList) obj).size();
                za zaVar = q4fVar.a;
                if (zaVar != null && (wdeVar = zaVar.j3) != null && zaVar.K) {
                    wdeVar.O(true);
                    return;
                }
                return;
            default:
                eaf eafVar = (eaf) obj2;
                if (((la6) obj) == la6.d && ((b2 = eafVar.s) == 2 || b2 == 3)) {
                    eafVar.s = (byte) 1;
                }
                eafVar.h.run();
                return;
        }
    }
}
