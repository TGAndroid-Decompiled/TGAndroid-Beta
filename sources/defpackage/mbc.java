package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mbc implements fkc {
    public final byte a;
    public final tbc b;

    public mbc(tbc tbcVar, byte b) {
        this.a = b;
        this.b = tbcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        tbc tbcVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                hhc hhcVar = (hhc) obj2;
                String[] strArr = tbcVar.Z1;
                arrayList.add(yfc.D(null));
                hhcVar.G = true;
                hhcVar.V();
                String str2 = tbcVar.V1;
                if (str2 != null) {
                    M0 = jbc.A0(jbc.F0(str2, null, null, false));
                } else {
                    M0 = fg6.M0(2131754983, null);
                }
                arrayList.add(nbc.i(3, "", M0, null, null));
                arrayList.add(rbc.i(4, tbcVar.R1, tbcVar.b2, new vpb(tbcVar, hhcVar, (byte) 6), new as8(tbcVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(jbc.F0(tbcVar.W1, null, null, false));
                if (tbcVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = f10.k(new StringBuilder(" ("), strArr[tbcVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(nbc.i(5, "", jbc.A0(sb.toString()), null, new lbc(tbcVar, (byte) 4)));
                arrayList.add(rbc.i(6, tbcVar.T1, false, null, new as8(tbcVar, (byte) 1), null));
                hhcVar.U();
                arrayList.add(yfc.D(null));
                hhcVar.V();
                arrayList.add(yfc.c(1, 2131232111, fg6.M0(2131743555, null)));
                hhcVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                tbcVar.c2 = -1;
                g61 g61Var = tbcVar.Q1;
                g61Var.setLoading(false);
                if (tL_error != null) {
                    er8.u(tbcVar.E, tbcVar.H0, tL_error, false);
                    g61Var.setText(fg6.M0(2131747506, null));
                    g61Var.setOnClickListener(new lbc(tbcVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    tbcVar.T1 = k97.h0(tL_messages_translateResult.result.get(0), false);
                    tbcVar.S1 = false;
                    tbcVar.a2.O(true);
                    return;
                } else {
                    g61Var.setText(fg6.M0(2131747506, null));
                    g61Var.setOnClickListener(new lbc(tbcVar, (byte) 1));
                    return;
                }
        }
    }
}
