package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gcc implements zkc {
    public final byte a;
    public final ncc b;

    public gcc(ncc nccVar, byte b) {
        this.a = b;
        this.b = nccVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        ncc nccVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                String[] strArr = nccVar.Z1;
                arrayList.add(sgc.D(null));
                bicVar.G = true;
                bicVar.V();
                String str2 = nccVar.V1;
                if (str2 != null) {
                    M0 = dcc.A0(dcc.F0(str2, null, null, false));
                } else {
                    M0 = kh6.M0(2131754983, null);
                }
                arrayList.add(hcc.i(3, "", M0, null, null));
                arrayList.add(lcc.i(4, nccVar.R1, nccVar.b2, new ahb(nccVar, bicVar, (byte) 8), new ft8(nccVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(dcc.F0(nccVar.W1, null, null, false));
                if (nccVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = k10.k(new StringBuilder(" ("), strArr[nccVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(hcc.i(5, "", dcc.A0(sb.toString()), null, new fcc(nccVar, (byte) 4)));
                arrayList.add(lcc.i(6, nccVar.T1, false, null, new ft8(nccVar, (byte) 1), null));
                bicVar.U();
                arrayList.add(sgc.D(null));
                bicVar.V();
                arrayList.add(sgc.c(1, 2131232113, kh6.M0(2131743546, null)));
                bicVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                nccVar.c2 = -1;
                l61 l61Var = nccVar.Q1;
                l61Var.setLoading(false);
                if (tL_error != null) {
                    js8.u(nccVar.E, nccVar.H0, tL_error, false);
                    l61Var.setText(kh6.M0(2131747497, null));
                    l61Var.setOnClickListener(new fcc(nccVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    nccVar.T1 = pa7.h0(tL_messages_translateResult.result.get(0), false);
                    nccVar.S1 = false;
                    nccVar.a2.O(true);
                    return;
                } else {
                    l61Var.setText(kh6.M0(2131747497, null));
                    l61Var.setOnClickListener(new fcc(nccVar, (byte) 1));
                    return;
                }
        }
    }
}
