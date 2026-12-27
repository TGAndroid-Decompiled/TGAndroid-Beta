package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d8e implements jhe {
    public final byte a;
    public final l8e b;

    public d8e(l8e l8eVar, byte b) {
        this.a = b;
        this.b = l8eVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        l8e l8eVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                String[] strArr = l8eVar.c2;
                arrayList.add(lce.E(null));
                wdeVar.J = true;
                wdeVar.V();
                String str2 = l8eVar.Y1;
                if (str2 != null) {
                    M0 = a8e.B0(a8e.G0(str2, null, null));
                } else {
                    M0 = qo6.M0(2131754983, null);
                }
                arrayList.add(e8e.i(3, "", M0, null, null));
                arrayList.add(j8e.i(4, l8eVar.U1, l8eVar.e2, new tld(l8eVar, wdeVar, (byte) 6), new d29(l8eVar, (byte) 2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(a8e.G0(l8eVar.Z1, null, null));
                if (l8eVar.a2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = w50.k(new StringBuilder(" ("), strArr[l8eVar.a2], ")");
                }
                sb.append(str);
                arrayList.add(e8e.i(5, "", a8e.B0(sb.toString()), null, new c8e(l8eVar, (byte) 4)));
                arrayList.add(j8e.i(6, l8eVar.W1, false, null, new d29(l8eVar, (byte) 2), null));
                wdeVar.U();
                arrayList.add(lce.E(null));
                wdeVar.V();
                arrayList.add(lce.c(1, 2131232118, qo6.M0(2131743407, null)));
                wdeVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                l8eVar.f2 = -1;
                z71 z71Var = l8eVar.T1;
                z71Var.setLoading(false);
                if (tL_error != null) {
                    g19.v(l8eVar.H, l8eVar.K0, tL_error, false);
                    z71Var.setText(qo6.M0(2131747396, null));
                    z71Var.setOnClickListener(new c8e(l8eVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    l8eVar.W1 = vh7.i0(tL_messages_translateResult.result.get(0), false);
                    l8eVar.V1 = false;
                    l8eVar.d2.O(true);
                    return;
                } else {
                    z71Var.setText(qo6.M0(2131747396, null));
                    z71Var.setOnClickListener(new c8e(l8eVar, (byte) 1));
                    return;
                }
        }
    }
}
