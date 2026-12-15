package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class eec implements vmc {
    public final byte a;
    public final lec b;

    public eec(lec lecVar, byte b) {
        this.a = b;
        this.b = lecVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        lec lecVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                vjc vjcVar = (vjc) obj2;
                String[] strArr = lecVar.Z1;
                arrayList.add(kic.E(null));
                vjcVar.G = true;
                vjcVar.V();
                String str2 = lecVar.V1;
                if (str2 != null) {
                    M0 = bec.A0(bec.F0(str2, null, null, false));
                } else {
                    M0 = ki6.M0(2131754983, null);
                }
                arrayList.add(fec.i(3, "", M0, null, null));
                arrayList.add(jec.i(4, lecVar.R1, lecVar.b2, new msb(lecVar, vjcVar, (byte) 6), new bu8(lecVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(bec.F0(lecVar.W1, null, null, false));
                if (lecVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = o40.l(new StringBuilder(" ("), strArr[lecVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(fec.i(5, "", bec.A0(sb.toString()), null, new dec(lecVar, (byte) 4)));
                arrayList.add(jec.i(6, lecVar.T1, false, null, new bu8(lecVar, (byte) 1), null));
                vjcVar.U();
                arrayList.add(kic.E(null));
                vjcVar.V();
                arrayList.add(kic.c(1, 2131232113, ki6.M0(2131743516, null)));
                vjcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                lecVar.c2 = -1;
                o61 o61Var = lecVar.Q1;
                o61Var.setLoading(false);
                if (tL_error != null) {
                    ft8.v(lecVar.E, lecVar.H0, tL_error, false);
                    o61Var.setText(ki6.M0(2131747473, null));
                    o61Var.setOnClickListener(new dec(lecVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    lecVar.T1 = db7.h0(tL_messages_translateResult.result.get(0), false);
                    lecVar.S1 = false;
                    lecVar.a2.O(true);
                    return;
                } else {
                    o61Var.setText(ki6.M0(2131747473, null));
                    o61Var.setOnClickListener(new dec(lecVar, (byte) 1));
                    return;
                }
        }
    }
}
