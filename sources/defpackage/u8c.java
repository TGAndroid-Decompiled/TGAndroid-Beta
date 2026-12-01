package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u8c implements ihc {
    public final byte a;
    public final b9c b;

    public u8c(b9c b9cVar, byte b) {
        this.a = b;
        this.b = b9cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        b9c b9cVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                lec lecVar = (lec) obj2;
                String[] strArr = b9cVar.Z1;
                arrayList.add(cdc.C(null));
                lecVar.G = true;
                lecVar.V();
                String str2 = b9cVar.V1;
                if (str2 != null) {
                    M0 = r8c.z0(r8c.E0(str2, null, null));
                } else {
                    M0 = ue6.M0(2131754983, null);
                }
                arrayList.add(v8c.i(3, "", M0, null, null));
                arrayList.add(z8c.i(4, b9cVar.R1, b9cVar.b2, new dnb(b9cVar, lecVar, (byte) 5), new rp8(b9cVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(r8c.E0(b9cVar.W1, null, null));
                if (b9cVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = m00.k(new StringBuilder(" ("), strArr[b9cVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(v8c.i(5, "", r8c.z0(sb.toString()), null, new t8c(b9cVar, (byte) 4)));
                arrayList.add(z8c.i(6, b9cVar.T1, false, null, new rp8(b9cVar, (byte) 1), null));
                lecVar.U();
                arrayList.add(cdc.C(null));
                lecVar.V();
                arrayList.add(cdc.c(1, 2131232111, ue6.M0(2131743605, null)));
                lecVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                b9cVar.c2 = -1;
                o51 o51Var = b9cVar.Q1;
                o51Var.setLoading(false);
                if (tL_error != null) {
                    vo8.u(b9cVar.E, b9cVar.H0, tL_error, false);
                    o51Var.setText(ue6.M0(2131747550, null));
                    o51Var.setOnClickListener(new t8c(b9cVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    b9cVar.T1 = z77.h0(tL_messages_translateResult.result.get(0), false);
                    b9cVar.S1 = false;
                    b9cVar.a2.O(true);
                    return;
                } else {
                    o51Var.setText(ue6.M0(2131747550, null));
                    o51Var.setOnClickListener(new t8c(b9cVar, (byte) 1));
                    return;
                }
        }
    }
}
