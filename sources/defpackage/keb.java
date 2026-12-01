package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class keb implements shc {
    public final byte a;
    public final teb b;

    public keb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                yeb yebVar = tebVar.a0;
                yebVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = yebVar.q1;
                hashSet.clear();
                if (yebVar.A1 && yebVar.w1) {
                    yebVar.w1 = false;
                }
                shc shcVar = yebVar.M1;
                if (shcVar != null) {
                    shcVar.a(yebVar.i1);
                }
                efb efbVar = yebVar.N1;
                if (efbVar != null) {
                    efbVar.a(new HashSet(hashSet));
                }
                tebVar.h(true);
                return;
            case 1:
                yeb yebVar2 = tebVar.a0;
                int i = yeb.T1;
                yebVar2.B0(new web(5, yebVar2.a, (ArrayList) obj), new ja8(yebVar2, (byte) 1), false);
                return;
            case 2:
                yeb yebVar3 = tebVar.a0;
                HashSet hashSet2 = yebVar3.q1;
                hashSet2.add(Integer.valueOf(((xab) obj).a));
                tebVar.h(true);
                efb efbVar2 = yebVar3.N1;
                if (efbVar2 != null) {
                    efbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                tebVar.J = str;
                tebVar.h(false);
                return;
        }
    }
}
