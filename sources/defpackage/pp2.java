package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
public final class pp2 implements w7f {
    public final byte a;
    public final tp2 b;

    public pp2(tp2 tp2Var, byte b) {
        this.a = b;
        this.b = tp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ArrayList<mxb> arrayList;
        String str;
        String str2;
        int i;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i2 = 0;
        tp2 tp2Var = this.b;
        switch (b) {
            case 0:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    u41.b0(tp2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                arrayList2.add(d3f.l(140, tp2Var.s));
                if (pe2.y(1, tp2Var.M)) {
                    tub tubVar = tp2Var.M;
                    if (tubVar != null && (chatPhoto = tubVar.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751775;
                    } else {
                        i = 2131751774;
                    }
                    d3f c = d3f.c(141, 2131232527, ki6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(d3f.G(2, nm.M(14.0f)));
                    arrayList2.add(d3f.u(0, ki6.M0(2131751797, null)));
                    arrayList2.add(d3f.j(7, tp2Var.r));
                    arrayList2.add(d3f.G(1, nm.M(14.0f)));
                }
                if (pe2.w(2, tp2Var.M)) {
                    arrayList2.add(d3f.u(3, ki6.M0(2131751795, null)));
                    d3f z = d3f.z(150, ki6.M0(2131751766, null), ki6.M0(2131751765, null));
                    z.N(tp2Var.n);
                    arrayList2.add(z);
                    d3f z2 = d3f.z(151, ki6.M0(2131751764, null), ki6.M0(2131751763, null));
                    z2.N(!tp2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(d3f.G(4, nm.M(14.0f)));
                }
                if (pe2.N(tp2Var.M)) {
                    String M0 = ki6.M0(2131751888, null);
                    vub vubVar = tp2Var.N;
                    String str3 = "";
                    if (vubVar == null) {
                        str = "";
                    } else {
                        str = Integer.toString(vubVar.admins_count);
                    }
                    arrayList2.add(d3f.d(142, 2131232064, M0, str));
                    String M02 = ki6.M0(2131751818, null);
                    vub vubVar2 = tp2Var.N;
                    if (vubVar2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(vubVar2.requests_pending);
                    }
                    arrayList2.add(d3f.d(143, 2131231035, M02, str2));
                    String M03 = ki6.M0(2131751804, null);
                    vub vubVar3 = tp2Var.N;
                    if (vubVar3 != null) {
                        str3 = Integer.toString(vubVar3.kicked_count);
                    }
                    arrayList2.add(d3f.d(144, 2131232430, M03, str3));
                }
                arrayList2.add(d3f.G(5, nm.M(14.0f)));
                d3f c2 = d3f.c(146, 2131232191, ki6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                vub vubVar4 = tp2Var.N;
                if (vubVar4 != null && (arrayList = vubVar4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        mxb mxbVar = arrayList.get(i2);
                        i2++;
                        arrayList2.add(d3f.x(tp2Var.getMessagesController().f2(fj3.n(mxbVar.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
