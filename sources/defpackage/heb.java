package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class heb implements phc {
    public final byte a;
    public final qeb b;

    public heb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                veb vebVar = qebVar.a0;
                vebVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = vebVar.q1;
                hashSet.clear();
                if (vebVar.A1 && vebVar.w1) {
                    vebVar.w1 = false;
                }
                phc phcVar = vebVar.M1;
                if (phcVar != null) {
                    phcVar.a(vebVar.i1);
                }
                cfb cfbVar = vebVar.N1;
                if (cfbVar != null) {
                    cfbVar.a(new HashSet(hashSet));
                }
                qebVar.h(true);
                return;
            case 1:
                veb vebVar2 = qebVar.a0;
                int i = veb.T1;
                vebVar2.B0(new teb(5, vebVar2.a, (ArrayList) obj), new ga8(vebVar2, (byte) 1), false);
                return;
            case 2:
                veb vebVar3 = qebVar.a0;
                HashSet hashSet2 = vebVar3.q1;
                hashSet2.add(Integer.valueOf(((uab) obj).a));
                qebVar.h(true);
                cfb cfbVar2 = vebVar3.N1;
                if (cfbVar2 != null) {
                    cfbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                qebVar.J = str;
                qebVar.h(false);
                return;
        }
    }
}
