package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tdc implements jmc {
    public final byte a;
    public final aec b;

    public tdc(aec aecVar, byte b) {
        this.a = b;
        this.b = aecVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        aec aecVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kjc kjcVar = (kjc) obj2;
                String[] strArr = aecVar.Z1;
                arrayList.add(zhc.E(null));
                kjcVar.G = true;
                kjcVar.V();
                String str2 = aecVar.V1;
                if (str2 != null) {
                    M0 = qdc.A0(qdc.F0(str2, null, null, false));
                } else {
                    M0 = fi6.M0(2131754983, null);
                }
                arrayList.add(udc.i(3, "", M0, null, null));
                arrayList.add(ydc.i(4, aecVar.R1, aecVar.b2, new yrb(aecVar, kjcVar, (byte) 6), new vt8(aecVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(qdc.F0(aecVar.W1, null, null, false));
                if (aecVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = o40.l(new StringBuilder(" ("), strArr[aecVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(udc.i(5, "", qdc.A0(sb.toString()), null, new sdc(aecVar, (byte) 4)));
                arrayList.add(ydc.i(6, aecVar.T1, false, null, new vt8(aecVar, (byte) 1), null));
                kjcVar.U();
                arrayList.add(zhc.E(null));
                kjcVar.V();
                arrayList.add(zhc.c(1, 2131232113, fi6.M0(2131743516, null)));
                kjcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                aecVar.c2 = -1;
                o61 o61Var = aecVar.Q1;
                o61Var.setLoading(false);
                if (tL_error != null) {
                    zs8.v(aecVar.E, aecVar.H0, tL_error, false);
                    o61Var.setText(fi6.M0(2131747473, null));
                    o61Var.setOnClickListener(new sdc(aecVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    aecVar.T1 = xa7.h0(tL_messages_translateResult.result.get(0), false);
                    aecVar.S1 = false;
                    aecVar.a2.O(true);
                    return;
                } else {
                    o61Var.setText(fi6.M0(2131747473, null));
                    o61Var.setOnClickListener(new sdc(aecVar, (byte) 1));
                    return;
                }
        }
    }
}
