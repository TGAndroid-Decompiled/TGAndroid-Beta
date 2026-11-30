package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class s7c implements ggc {
    public final byte a;
    public final z7c b;

    public s7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                String[] strArr = z7cVar.d2;
                arrayList.add(acc.C(null));
                jdcVar.G = true;
                jdcVar.V();
                String str2 = z7cVar.Z1;
                if (str2 != null) {
                    M0 = p7c.F0(p7c.K0(str2, null, null));
                } else {
                    M0 = xd6.M0(2131754983, null);
                }
                arrayList.add(t7c.i(3, "", M0, null, null));
                arrayList.add(x7c.i(4, z7cVar.V1, z7cVar.f2, new anb(z7cVar, jdcVar, (byte) 4), new qo8(z7cVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(p7c.K0(z7cVar.a2, null, null));
                if (z7cVar.b2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = b00.k(new StringBuilder(" ("), strArr[z7cVar.b2], ")");
                }
                sb.append(str);
                arrayList.add(t7c.i(5, "", p7c.F0(sb.toString()), null, new r7c(z7cVar, (byte) 4)));
                arrayList.add(x7c.i(6, z7cVar.X1, false, null, new qo8(z7cVar, (byte) 1), null));
                jdcVar.U();
                arrayList.add(acc.C(null));
                jdcVar.V();
                arrayList.add(acc.c(1, 2131232111, xd6.M0(2131743605, null)));
                jdcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                z7cVar.g2 = -1;
                d51 d51Var = z7cVar.U1;
                d51Var.setLoading(false);
                if (tL_error != null) {
                    tn8.u(z7cVar.F, z7cVar.J0, tL_error, false);
                    d51Var.setText(xd6.M0(2131747550, null));
                    d51Var.setOnClickListener(new r7c(z7cVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    z7cVar.X1 = a77.h0(tL_messages_translateResult.result.get(0), false);
                    z7cVar.W1 = false;
                    z7cVar.e2.O(true);
                    return;
                } else {
                    d51Var.setText(xd6.M0(2131747550, null));
                    d51Var.setOnClickListener(new r7c(z7cVar, (byte) 1));
                    return;
                }
        }
    }
}
