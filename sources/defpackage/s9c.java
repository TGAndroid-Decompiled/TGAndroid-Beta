package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class s9c implements jic {
    public final byte a;
    public final z9c b;

    public s9c(z9c z9cVar, byte b) {
        this.a = b;
        this.b = z9cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        z9c z9cVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                String[] strArr = z9cVar.Z1;
                arrayList.add(cec.D(null));
                lfcVar.G = true;
                lfcVar.V();
                String str2 = z9cVar.V1;
                if (str2 != null) {
                    M0 = p9c.z0(p9c.E0(str2, null, null));
                } else {
                    M0 = qf6.M0(2131754983, null);
                }
                arrayList.add(t9c.i(3, "", M0, null, null));
                arrayList.add(x9c.i(4, z9cVar.R1, z9cVar.b2, new aob(z9cVar, lfcVar, (byte) 5), new kq8(z9cVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(p9c.E0(z9cVar.W1, null, null));
                if (z9cVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = a10.k(new StringBuilder(" ("), strArr[z9cVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(t9c.i(5, "", p9c.z0(sb.toString()), null, new r9c(z9cVar, (byte) 4)));
                arrayList.add(x9c.i(6, z9cVar.T1, false, null, new kq8(z9cVar, (byte) 1), null));
                lfcVar.U();
                arrayList.add(cec.D(null));
                lfcVar.V();
                arrayList.add(cec.c(1, 2131232111, qf6.M0(2131743597, null)));
                lfcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                z9cVar.c2 = -1;
                b61 b61Var = z9cVar.Q1;
                b61Var.setLoading(false);
                if (tL_error != null) {
                    op8.u(z9cVar.E, z9cVar.H0, tL_error, false);
                    b61Var.setText(qf6.M0(2131747545, null));
                    b61Var.setOnClickListener(new r9c(z9cVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    z9cVar.T1 = u87.h0(tL_messages_translateResult.result.get(0), false);
                    z9cVar.S1 = false;
                    z9cVar.a2.O(true);
                    return;
                } else {
                    b61Var.setText(qf6.M0(2131747545, null));
                    b61Var.setOnClickListener(new r9c(z9cVar, (byte) 1));
                    return;
                }
        }
    }
}
