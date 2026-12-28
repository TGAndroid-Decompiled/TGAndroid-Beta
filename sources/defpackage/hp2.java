package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
public final class hp2 implements w7f {
    public final byte a;
    public final mp2 b;

    public hp2(mp2 mp2Var, byte b) {
        this.a = b;
        this.b = mp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        mp2 mp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                arrayList.add(d3f.l(0, mp2Var.h));
                d3f c = d3f.c(1, 2131232191, ki6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(d3f.G(2, nm.M(14.0f)));
                ArrayList arrayList2 = mp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(d3f.u(3, ki6.M0(2131751892, null)));
                    ArrayList arrayList3 = mp2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        tub tubVar = (tub) obj3;
                        vub P0 = mp2Var.getMessagesController().P0(tubVar.id);
                        d3f x = d3f.x(tubVar);
                        long j = tubVar.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<mxb> arrayList4 = P0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = ki6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = ki6.M0(2131748418, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    return;
                }
                return;
            default:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    u41.b0(mp2Var).g0(tL_error, false);
                    return;
                } else {
                    cr2.d(0, mp2Var.b, mp2Var);
                    return;
                }
        }
    }
}
