package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gbc implements yjc {
    public final byte a;
    public final nbc b;

    public gbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ahc ahcVar = (ahc) obj2;
                String[] strArr = nbcVar.Z1;
                arrayList.add(rfc.D(null));
                ahcVar.G = true;
                ahcVar.V();
                String str2 = nbcVar.V1;
                if (str2 != null) {
                    M0 = dbc.A0(dbc.F0(str2, null, null));
                } else {
                    M0 = ag6.M0(2131754983, null);
                }
                arrayList.add(hbc.i(3, "", M0, null, null));
                arrayList.add(lbc.i(4, nbcVar.R1, nbcVar.b2, new npb(nbcVar, ahcVar, (byte) 6), new tr8(nbcVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(dbc.F0(nbcVar.W1, null, null));
                if (nbcVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = a10.k(new StringBuilder(" ("), strArr[nbcVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(hbc.i(5, "", dbc.A0(sb.toString()), null, new fbc(nbcVar, (byte) 4)));
                arrayList.add(lbc.i(6, nbcVar.T1, false, null, new tr8(nbcVar, (byte) 1), null));
                ahcVar.U();
                arrayList.add(rfc.D(null));
                ahcVar.V();
                arrayList.add(rfc.c(1, 2131232111, ag6.M0(2131743554, null)));
                ahcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                nbcVar.c2 = -1;
                b61 b61Var = nbcVar.Q1;
                b61Var.setLoading(false);
                if (tL_error != null) {
                    xq8.u(nbcVar.E, nbcVar.H0, tL_error, false);
                    b61Var.setText(ag6.M0(2131747505, null));
                    b61Var.setOnClickListener(new fbc(nbcVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    nbcVar.T1 = e97.h0(tL_messages_translateResult.result.get(0), false);
                    nbcVar.S1 = false;
                    nbcVar.a2.O(true);
                    return;
                } else {
                    b61Var.setText(ag6.M0(2131747505, null));
                    b61Var.setOnClickListener(new fbc(nbcVar, (byte) 1));
                    return;
                }
        }
    }
}
