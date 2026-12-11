package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class acc implements qkc {
    public final byte a;
    public final hcc b;

    public acc(hcc hccVar, byte b) {
        this.a = b;
        this.b = hccVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        hcc hccVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                String[] strArr = hccVar.Z1;
                arrayList.add(ggc.D(null));
                rhcVar.G = true;
                rhcVar.V();
                String str2 = hccVar.V1;
                if (str2 != null) {
                    M0 = xbc.A0(xbc.F0(str2, null, null, false));
                } else {
                    M0 = jh6.M0(2131754983, null);
                }
                arrayList.add(bcc.i(3, "", M0, null, null));
                arrayList.add(fcc.i(4, hccVar.R1, hccVar.b2, new tib(hccVar, rhcVar, (byte) 7), new vs8(hccVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(xbc.F0(hccVar.W1, null, null, false));
                if (hccVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = j10.k(new StringBuilder(" ("), strArr[hccVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(bcc.i(5, "", xbc.A0(sb.toString()), null, new zbc(hccVar, (byte) 4)));
                arrayList.add(fcc.i(6, hccVar.T1, false, null, new vs8(hccVar, (byte) 1), null));
                rhcVar.U();
                arrayList.add(ggc.D(null));
                rhcVar.V();
                arrayList.add(ggc.c(1, 2131232113, jh6.M0(2131743532, null)));
                rhcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                hccVar.c2 = -1;
                l61 l61Var = hccVar.Q1;
                l61Var.setLoading(false);
                if (tL_error != null) {
                    zr8.u(hccVar.E, hccVar.H0, tL_error, false);
                    l61Var.setText(jh6.M0(2131747489, null));
                    l61Var.setOnClickListener(new zbc(hccVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    hccVar.T1 = ca7.h0(tL_messages_translateResult.result.get(0), false);
                    hccVar.S1 = false;
                    hccVar.a2.O(true);
                    return;
                } else {
                    l61Var.setText(jh6.M0(2131747489, null));
                    l61Var.setOnClickListener(new zbc(hccVar, (byte) 1));
                    return;
                }
        }
    }
}
