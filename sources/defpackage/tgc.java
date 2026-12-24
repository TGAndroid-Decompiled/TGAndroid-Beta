package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tgc implements vpc {
    public final byte a;
    public final ahc b;

    public tgc(ahc ahcVar, byte b) {
        this.a = b;
        this.b = ahcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        ahc ahcVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                String[] strArr = ahcVar.Z1;
                arrayList.add(ykc.E(null));
                jmcVar.G = true;
                jmcVar.V();
                String str2 = ahcVar.V1;
                if (str2 != null) {
                    M0 = qgc.B0(qgc.G0(str2, null, null));
                } else {
                    M0 = wi6.M0(2131754983, null);
                }
                arrayList.add(ugc.i(3, "", M0, null, null));
                arrayList.add(ygc.i(4, ahcVar.R1, ahcVar.b2, new sub(ahcVar, jmcVar, (byte) 6), new sv8(ahcVar, (byte) 2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(qgc.G0(ahcVar.W1, null, null));
                if (ahcVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = o40.l(new StringBuilder(" ("), strArr[ahcVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(ugc.i(5, "", qgc.B0(sb.toString()), null, new sgc(ahcVar, (byte) 4)));
                arrayList.add(ygc.i(6, ahcVar.T1, false, null, new sv8(ahcVar, (byte) 2), null));
                jmcVar.U();
                arrayList.add(ykc.E(null));
                jmcVar.V();
                arrayList.add(ykc.c(1, 2131232117, wi6.M0(2131743435, null)));
                jmcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ahcVar.c2 = -1;
                l61 l61Var = ahcVar.Q1;
                l61Var.setLoading(false);
                if (tL_error != null) {
                    vu8.v(ahcVar.E, ahcVar.H0, tL_error, false);
                    l61Var.setText(wi6.M0(2131747424, null));
                    l61Var.setOnClickListener(new sgc(ahcVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    ahcVar.T1 = fc7.i0(tL_messages_translateResult.result.get(0), false);
                    ahcVar.S1 = false;
                    ahcVar.a2.O(true);
                    return;
                } else {
                    l61Var.setText(wi6.M0(2131747424, null));
                    l61Var.setOnClickListener(new sgc(ahcVar, (byte) 1));
                    return;
                }
        }
    }
}
