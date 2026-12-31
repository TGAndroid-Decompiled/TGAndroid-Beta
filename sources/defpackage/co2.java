package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
public final class co2 implements rjf {
    public final byte a;
    public final go2 b;

    public co2(go2 go2Var, byte b) {
        this.a = b;
        this.b = go2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ArrayList<eub> arrayList;
        String str;
        String str2;
        int i;
        wsb wsbVar;
        byte b = this.a;
        int i2 = 0;
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null) {
                    j41.b0(go2Var).f0(jxbVar, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                arrayList2.add(aff.l(140, go2Var.s));
                if (gd2.y(1, go2Var.M)) {
                    iqb iqbVar = go2Var.M;
                    if (iqbVar != null && (wsbVar = iqbVar.photo) != null && !(wsbVar instanceof ysb)) {
                        i = 2131751775;
                    } else {
                        i = 2131751774;
                    }
                    aff c = aff.c(141, 2131232527, rf6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(aff.G(2, pm.M(14.0f)));
                    arrayList2.add(aff.u(0, rf6.M0(2131751797, null)));
                    arrayList2.add(aff.j(7, go2Var.r));
                    arrayList2.add(aff.G(1, pm.M(14.0f)));
                }
                if (gd2.w(2, go2Var.M)) {
                    arrayList2.add(aff.u(3, rf6.M0(2131751795, null)));
                    aff z = aff.z(150, rf6.M0(2131751766, null), rf6.M0(2131751765, null));
                    z.N(go2Var.n);
                    arrayList2.add(z);
                    aff z2 = aff.z(151, rf6.M0(2131751764, null), rf6.M0(2131751763, null));
                    z2.N(!go2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(aff.G(4, pm.M(14.0f)));
                }
                if (gd2.N(go2Var.M)) {
                    String M0 = rf6.M0(2131751888, null);
                    lqb lqbVar = go2Var.N;
                    String str3 = "";
                    if (lqbVar == null) {
                        str = "";
                    } else {
                        str = Integer.toString(lqbVar.admins_count);
                    }
                    arrayList2.add(aff.d(142, 2131232064, M0, str));
                    String M02 = rf6.M0(2131751818, null);
                    lqb lqbVar2 = go2Var.N;
                    if (lqbVar2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(lqbVar2.requests_pending);
                    }
                    arrayList2.add(aff.d(143, 2131231035, M02, str2));
                    String M03 = rf6.M0(2131751804, null);
                    lqb lqbVar3 = go2Var.N;
                    if (lqbVar3 != null) {
                        str3 = Integer.toString(lqbVar3.kicked_count);
                    }
                    arrayList2.add(aff.d(144, 2131232430, M03, str3));
                }
                arrayList2.add(aff.G(5, pm.M(14.0f)));
                aff c2 = aff.c(146, 2131232191, rf6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                lqb lqbVar4 = go2Var.N;
                if (lqbVar4 != null && (arrayList = lqbVar4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        eub eubVar = arrayList.get(i2);
                        i2++;
                        arrayList2.add(aff.x(go2Var.getMessagesController().f2(nth.n(eubVar.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
