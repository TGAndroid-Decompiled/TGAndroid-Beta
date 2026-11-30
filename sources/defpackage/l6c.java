package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class l6c implements zec {
    public final byte a;
    public final s6c b;

    public l6c(s6c s6cVar, byte b) {
        this.a = b;
        this.b = s6cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        s6c s6cVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                String[] strArr = s6cVar.d2;
                arrayList.add(tac.C(null));
                cccVar.G = true;
                cccVar.V();
                String str2 = s6cVar.Z1;
                if (str2 != null) {
                    M0 = i6c.F0(i6c.K0(str2, null, null));
                } else {
                    M0 = sc6.M0(2131754983, null);
                }
                arrayList.add(m6c.i(3, "", M0, null, null));
                arrayList.add(q6c.i(4, s6cVar.V1, s6cVar.f2, new slb(s6cVar, cccVar, (byte) 4), new in8(s6cVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(i6c.K0(s6cVar.a2, null, null));
                if (s6cVar.b2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = b00.k(new StringBuilder(" ("), strArr[s6cVar.b2], ")");
                }
                sb.append(str);
                arrayList.add(m6c.i(5, "", i6c.F0(sb.toString()), null, new k6c(s6cVar, (byte) 4)));
                arrayList.add(q6c.i(6, s6cVar.X1, false, null, new in8(s6cVar, (byte) 1), null));
                cccVar.U();
                arrayList.add(tac.C(null));
                cccVar.V();
                arrayList.add(tac.c(1, 2131232111, sc6.M0(2131743605, null)));
                cccVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                s6cVar.g2 = -1;
                d51 d51Var = s6cVar.U1;
                d51Var.setLoading(false);
                if (tL_error != null) {
                    km8.u(s6cVar.F, s6cVar.J0, tL_error, false);
                    d51Var.setText(sc6.M0(2131747550, null));
                    d51Var.setOnClickListener(new k6c(s6cVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    s6cVar.X1 = y57.h0(tL_messages_translateResult.result.get(0), false);
                    s6cVar.W1 = false;
                    s6cVar.e2.O(true);
                    return;
                } else {
                    d51Var.setText(sc6.M0(2131747550, null));
                    d51Var.setOnClickListener(new k6c(s6cVar, (byte) 1));
                    return;
                }
        }
    }
}
