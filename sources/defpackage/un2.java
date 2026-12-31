package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
public final class un2 implements rjf {
    public final byte a;
    public final zn2 b;

    public un2(zn2 zn2Var, byte b) {
        this.a = b;
        this.b = zn2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        zn2 zn2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                arrayList.add(aff.l(0, zn2Var.h));
                aff c = aff.c(1, 2131232191, rf6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(aff.G(2, pm.M(14.0f)));
                ArrayList arrayList2 = zn2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(aff.u(3, rf6.M0(2131751892, null)));
                    ArrayList arrayList3 = zn2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        iqb iqbVar = (iqb) obj3;
                        lqb P0 = zn2Var.getMessagesController().P0(iqbVar.id);
                        aff x = aff.x(iqbVar);
                        long j = iqbVar.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<eub> arrayList4 = P0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = rf6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = rf6.M0(2131748415, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    return;
                }
                return;
            default:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null) {
                    j41.b0(zn2Var).f0(jxbVar, false);
                    return;
                } else {
                    qoh.d(0, zn2Var.b, zn2Var);
                    return;
                }
        }
    }
}
