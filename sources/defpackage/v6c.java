package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v6c implements kfc {
    public final byte a;
    public final c7c b;

    public v6c(c7c c7cVar, byte b) {
        this.a = b;
        this.b = c7cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        c7c c7cVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                String[] strArr = c7cVar.d2;
                arrayList.add(ebc.C(null));
                nccVar.G = true;
                nccVar.V();
                String str2 = c7cVar.Z1;
                if (str2 != null) {
                    M0 = s6c.F0(s6c.K0(str2, null, null));
                } else {
                    M0 = nd6.M0(2131754983, null);
                }
                arrayList.add(w6c.i(3, "", M0, null, null));
                arrayList.add(a7c.i(4, c7cVar.V1, c7cVar.f2, new jmb(c7cVar, nccVar, (byte) 3), new ua4(c7cVar, (byte) 2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(s6c.K0(c7cVar.a2, null, null));
                if (c7cVar.b2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = b10.k(new StringBuilder(" ("), strArr[c7cVar.b2], ")");
                }
                sb.append(str);
                arrayList.add(w6c.i(5, "", s6c.F0(sb.toString()), null, new u6c(c7cVar, (byte) 4)));
                arrayList.add(a7c.i(6, c7cVar.X1, false, null, new ua4(c7cVar, (byte) 2), null));
                nccVar.U();
                arrayList.add(ebc.C(null));
                nccVar.V();
                arrayList.add(ebc.c(1, 2131232109, nd6.M0(2131743581, null)));
                nccVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                c7cVar.g2 = -1;
                c61 c61Var = c7cVar.U1;
                c61Var.setLoading(false);
                if (tL_error != null) {
                    um8.u(c7cVar.F, c7cVar.J0, tL_error, false);
                    c61Var.setText(nd6.M0(2131747526, null));
                    c61Var.setOnClickListener(new u6c(c7cVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    c7cVar.X1 = s67.h0(tL_messages_translateResult.result.get(0), false);
                    c7cVar.W1 = false;
                    c7cVar.e2.O(true);
                    return;
                } else {
                    c61Var.setText(nd6.M0(2131747526, null));
                    c61Var.setOnClickListener(new u6c(c7cVar, (byte) 1));
                    return;
                }
        }
    }
}
