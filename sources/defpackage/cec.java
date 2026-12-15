package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cec implements smc {
    public final byte a;
    public final jec b;

    public cec(jec jecVar, byte b) {
        this.a = b;
        this.b = jecVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        jec jecVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                tjc tjcVar = (tjc) obj2;
                String[] strArr = jecVar.Z1;
                arrayList.add(iic.E(null));
                tjcVar.G = true;
                tjcVar.V();
                String str2 = jecVar.V1;
                if (str2 != null) {
                    M0 = zdc.A0(zdc.F0(str2, null, null, false));
                } else {
                    M0 = ii6.M0(2131754983, null);
                }
                arrayList.add(dec.i(3, "", M0, null, null));
                arrayList.add(hec.i(4, jecVar.R1, jecVar.b2, new jsb(jecVar, tjcVar, (byte) 6), new zt8(jecVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(zdc.F0(jecVar.W1, null, null, false));
                if (jecVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = o40.l(new StringBuilder(" ("), strArr[jecVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(dec.i(5, "", zdc.A0(sb.toString()), null, new bec(jecVar, (byte) 4)));
                arrayList.add(hec.i(6, jecVar.T1, false, null, new zt8(jecVar, (byte) 1), null));
                tjcVar.U();
                arrayList.add(iic.E(null));
                tjcVar.V();
                arrayList.add(iic.c(1, 2131232113, ii6.M0(2131743516, null)));
                tjcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                jecVar.c2 = -1;
                o61 o61Var = jecVar.Q1;
                o61Var.setLoading(false);
                if (tL_error != null) {
                    dt8.v(jecVar.E, jecVar.H0, tL_error, false);
                    o61Var.setText(ii6.M0(2131747473, null));
                    o61Var.setOnClickListener(new bec(jecVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    jecVar.T1 = bb7.h0(tL_messages_translateResult.result.get(0), false);
                    jecVar.S1 = false;
                    jecVar.a2.O(true);
                    return;
                } else {
                    o61Var.setText(ii6.M0(2131747473, null));
                    o61Var.setOnClickListener(new bec(jecVar, (byte) 1));
                    return;
                }
        }
    }
}
