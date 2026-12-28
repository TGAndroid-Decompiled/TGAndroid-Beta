package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bze implements w7f {
    public final byte a;
    public final ize b;

    public bze(ize izeVar, byte b) {
        this.a = b;
        this.b = izeVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        ize izeVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                String[] strArr = izeVar.c2;
                arrayList.add(d3f.E(null));
                o4fVar.J = true;
                o4fVar.V();
                String str2 = izeVar.Y1;
                if (str2 != null) {
                    M0 = yye.B0(yye.G0(str2, null, null));
                } else {
                    M0 = ki6.M0(2131754983, null);
                }
                arrayList.add(cze.i(3, "", M0, null, null));
                arrayList.add(gze.i(4, izeVar.U1, izeVar.e2, new lde(izeVar, o4fVar, (byte) 6), new tt8(izeVar, (byte) 2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(yye.G0(izeVar.Z1, null, null));
                if (izeVar.a2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = h50.k(new StringBuilder(" ("), strArr[izeVar.a2], ")");
                }
                sb.append(str);
                arrayList.add(cze.i(5, "", yye.B0(sb.toString()), null, new aze(izeVar, (byte) 4)));
                arrayList.add(gze.i(6, izeVar.W1, false, null, new tt8(izeVar, (byte) 2), null));
                o4fVar.U();
                arrayList.add(d3f.E(null));
                o4fVar.V();
                arrayList.add(d3f.c(1, 2131232118, ki6.M0(2131743407, null)));
                o4fVar.U();
                return;
            default:
                ied iedVar = (ied) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                izeVar.f2 = -1;
                v61 v61Var = izeVar.T1;
                v61Var.setLoading(false);
                if (tL_error != null) {
                    vs8.v(izeVar.H, izeVar.K0, tL_error, false);
                    v61Var.setText(ki6.M0(2131747396, null));
                    v61Var.setOnClickListener(new aze(izeVar, (byte) 0));
                    return;
                } else if (iedVar != null && !iedVar.result.isEmpty()) {
                    izeVar.W1 = xa7.i0(iedVar.result.get(0), false);
                    izeVar.V1 = false;
                    izeVar.d2.O(true);
                    return;
                } else {
                    v61Var.setText(ki6.M0(2131747396, null));
                    v61Var.setOnClickListener(new aze(izeVar, (byte) 1));
                    return;
                }
        }
    }
}
