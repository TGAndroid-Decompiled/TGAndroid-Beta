package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rnc implements vwc {
    public final byte a;
    public final ync b;

    public rnc(ync yncVar, byte b) {
        this.a = b;
        this.b = yncVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        ync yncVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                String[] strArr = yncVar.c2;
                arrayList.add(yrc.E(null));
                jtcVar.J = true;
                jtcVar.V();
                String str2 = yncVar.Y1;
                if (str2 != null) {
                    M0 = onc.B0(onc.G0(str2, null, null));
                } else {
                    M0 = uo6.M0(2131754983, null);
                }
                arrayList.add(snc.i(3, "", M0, null, null));
                arrayList.add(wnc.i(4, yncVar.U1, yncVar.e2, new i1c(yncVar, jtcVar, (byte) 6), new h19(yncVar, (byte) 2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(onc.G0(yncVar.Z1, null, null));
                if (yncVar.a2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = y50.k(new StringBuilder(" ("), strArr[yncVar.a2], ")");
                }
                sb.append(str);
                arrayList.add(snc.i(5, "", onc.B0(sb.toString()), null, new qnc(yncVar, (byte) 4)));
                arrayList.add(wnc.i(6, yncVar.W1, false, null, new h19(yncVar, (byte) 2), null));
                jtcVar.U();
                arrayList.add(yrc.E(null));
                jtcVar.V();
                arrayList.add(yrc.c(1, 2131232118, uo6.M0(2131743407, null)));
                jtcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yncVar.f2 = -1;
                d81 d81Var = yncVar.T1;
                d81Var.setLoading(false);
                if (tL_error != null) {
                    k09.v(yncVar.H, yncVar.K0, tL_error, false);
                    d81Var.setText(uo6.M0(2131747396, null));
                    d81Var.setOnClickListener(new qnc(yncVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    yncVar.W1 = qh7.i0(tL_messages_translateResult.result.get(0), false);
                    yncVar.V1 = false;
                    yncVar.d2.O(true);
                    return;
                } else {
                    d81Var.setText(uo6.M0(2131747396, null));
                    d81Var.setOnClickListener(new qnc(yncVar, (byte) 1));
                    return;
                }
        }
    }
}
