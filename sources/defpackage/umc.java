package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class umc implements rvc {
    public final byte a;
    public final bnc b;

    public umc(bnc bncVar, byte b) {
        this.a = b;
        this.b = bncVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        bnc bncVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                String[] strArr = bncVar.c2;
                arrayList.add(zqc.E(null));
                kscVar.J = true;
                kscVar.V();
                String str2 = bncVar.Y1;
                if (str2 != null) {
                    M0 = rmc.A0(rmc.F0(str2, null, null, false));
                } else {
                    M0 = on6.M0(2131754983, null);
                }
                arrayList.add(vmc.i(3, "", M0, null, null));
                arrayList.add(zmc.i(4, bncVar.U1, bncVar.e2, new n0c(bncVar, kscVar, (byte) 6), new t09(bncVar, (byte) 2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(rmc.F0(bncVar.Z1, null, null, false));
                if (bncVar.a2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = y40.k(new StringBuilder(" ("), strArr[bncVar.a2], ")");
                }
                sb.append(str);
                arrayList.add(vmc.i(5, "", rmc.A0(sb.toString()), null, new tmc(bncVar, (byte) 4)));
                arrayList.add(zmc.i(6, bncVar.W1, false, null, new t09(bncVar, (byte) 2), null));
                kscVar.U();
                arrayList.add(zqc.E(null));
                kscVar.V();
                arrayList.add(zqc.c(1, 2131232117, on6.M0(2131743480, null)));
                kscVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                bncVar.f2 = -1;
                f71 f71Var = bncVar.T1;
                f71Var.setLoading(false);
                if (tL_error != null) {
                    wz8.v(bncVar.H, bncVar.K0, tL_error, false);
                    f71Var.setText(on6.M0(2131747437, null));
                    f71Var.setOnClickListener(new tmc(bncVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    bncVar.W1 = ug7.h0(tL_messages_translateResult.result.get(0), false);
                    bncVar.V1 = false;
                    bncVar.d2.O(true);
                    return;
                } else {
                    f71Var.setText(on6.M0(2131747437, null));
                    f71Var.setOnClickListener(new tmc(bncVar, (byte) 1));
                    return;
                }
        }
    }
}
