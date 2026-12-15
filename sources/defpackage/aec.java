package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class aec implements qmc {
    public final byte a;
    public final hec b;

    public aec(hec hecVar, byte b) {
        this.a = b;
        this.b = hecVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        hec hecVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rjc rjcVar = (rjc) obj2;
                String[] strArr = hecVar.Z1;
                arrayList.add(gic.E(null));
                rjcVar.G = true;
                rjcVar.V();
                String str2 = hecVar.V1;
                if (str2 != null) {
                    M0 = xdc.A0(xdc.F0(str2, null, null, false));
                } else {
                    M0 = hi6.M0(2131754983, null);
                }
                arrayList.add(bec.i(3, "", M0, null, null));
                arrayList.add(fec.i(4, hecVar.R1, hecVar.b2, new fsb(hecVar, rjcVar, (byte) 6), new yt8(hecVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(xdc.F0(hecVar.W1, null, null, false));
                if (hecVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = o40.l(new StringBuilder(" ("), strArr[hecVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(bec.i(5, "", xdc.A0(sb.toString()), null, new zdc(hecVar, (byte) 4)));
                arrayList.add(fec.i(6, hecVar.T1, false, null, new yt8(hecVar, (byte) 1), null));
                rjcVar.U();
                arrayList.add(gic.E(null));
                rjcVar.V();
                arrayList.add(gic.c(1, 2131232113, hi6.M0(2131743516, null)));
                rjcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                hecVar.c2 = -1;
                o61 o61Var = hecVar.Q1;
                o61Var.setLoading(false);
                if (tL_error != null) {
                    ct8.v(hecVar.E, hecVar.H0, tL_error, false);
                    o61Var.setText(hi6.M0(2131747473, null));
                    o61Var.setOnClickListener(new zdc(hecVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    hecVar.T1 = ab7.h0(tL_messages_translateResult.result.get(0), false);
                    hecVar.S1 = false;
                    hecVar.a2.O(true);
                    return;
                } else {
                    o61Var.setText(hi6.M0(2131747473, null));
                    o61Var.setOnClickListener(new zdc(hecVar, (byte) 1));
                    return;
                }
        }
    }
}
