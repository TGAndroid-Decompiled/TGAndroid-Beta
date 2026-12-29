package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
public final class ip2 implements nbf {
    public final byte a;
    public final np2 b;

    public ip2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                arrayList.add(v6f.l(0, np2Var.h));
                v6f c = v6f.c(1, 2131232191, fj6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(v6f.G(2, nm.M(14.0f)));
                ArrayList arrayList2 = np2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(v6f.u(3, fj6.M0(2131751892, null)));
                    ArrayList arrayList3 = np2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        bxb bxbVar = (bxb) obj3;
                        dxb P0 = np2Var.getMessagesController().P0(bxbVar.id);
                        v6f x = v6f.x(bxbVar);
                        long j = bxbVar.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<uzb> arrayList4 = P0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = fj6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = fj6.M0(2131748415, null);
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
                    v41.b0(np2Var).g0(tL_error, false);
                    return;
                } else {
                    dr2.d(0, np2Var.b, np2Var);
                    return;
                }
        }
    }
}
