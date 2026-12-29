package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
public final class qp2 implements nbf {
    public final byte a;
    public final up2 b;

    public qp2(up2 up2Var, byte b) {
        this.a = b;
        this.b = up2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ArrayList<uzb> arrayList;
        String str;
        String str2;
        int i;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i2 = 0;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    v41.b0(up2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                arrayList2.add(v6f.l(140, up2Var.s));
                if (qe2.y(1, up2Var.M)) {
                    bxb bxbVar = up2Var.M;
                    if (bxbVar != null && (chatPhoto = bxbVar.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751775;
                    } else {
                        i = 2131751774;
                    }
                    v6f c = v6f.c(141, 2131232527, fj6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(v6f.G(2, nm.M(14.0f)));
                    arrayList2.add(v6f.u(0, fj6.M0(2131751797, null)));
                    arrayList2.add(v6f.j(7, up2Var.r));
                    arrayList2.add(v6f.G(1, nm.M(14.0f)));
                }
                if (qe2.w(2, up2Var.M)) {
                    arrayList2.add(v6f.u(3, fj6.M0(2131751795, null)));
                    v6f z = v6f.z(150, fj6.M0(2131751766, null), fj6.M0(2131751765, null));
                    z.N(up2Var.n);
                    arrayList2.add(z);
                    v6f z2 = v6f.z(151, fj6.M0(2131751764, null), fj6.M0(2131751763, null));
                    z2.N(!up2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(v6f.G(4, nm.M(14.0f)));
                }
                if (qe2.N(up2Var.M)) {
                    String M0 = fj6.M0(2131751888, null);
                    dxb dxbVar = up2Var.N;
                    String str3 = "";
                    if (dxbVar == null) {
                        str = "";
                    } else {
                        str = Integer.toString(dxbVar.admins_count);
                    }
                    arrayList2.add(v6f.d(142, 2131232064, M0, str));
                    String M02 = fj6.M0(2131751818, null);
                    dxb dxbVar2 = up2Var.N;
                    if (dxbVar2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(dxbVar2.requests_pending);
                    }
                    arrayList2.add(v6f.d(143, 2131231035, M02, str2));
                    String M03 = fj6.M0(2131751804, null);
                    dxb dxbVar3 = up2Var.N;
                    if (dxbVar3 != null) {
                        str3 = Integer.toString(dxbVar3.kicked_count);
                    }
                    arrayList2.add(v6f.d(144, 2131232430, M03, str3));
                }
                arrayList2.add(v6f.G(5, nm.M(14.0f)));
                v6f c2 = v6f.c(146, 2131232191, fj6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                dxb dxbVar4 = up2Var.N;
                if (dxbVar4 != null && (arrayList = dxbVar4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        uzb uzbVar = arrayList.get(i2);
                        i2++;
                        arrayList2.add(v6f.x(up2Var.getMessagesController().f2(gj3.n(uzbVar.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
