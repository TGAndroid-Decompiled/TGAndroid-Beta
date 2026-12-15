package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class kjb implements xmc {
    public final byte a;
    public final sjb b;

    public kjb(sjb sjbVar, byte b) {
        this.a = b;
        this.b = sjbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sjb sjbVar = this.b;
        switch (b) {
            case 0:
                yjb yjbVar = sjbVar.a0;
                yjbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = yjbVar.q1;
                hashSet.clear();
                if (yjbVar.A1 && yjbVar.w1) {
                    yjbVar.w1 = false;
                }
                xmc xmcVar = yjbVar.M1;
                if (xmcVar != null) {
                    xmcVar.a(yjbVar.i1);
                }
                ekb ekbVar = yjbVar.N1;
                if (ekbVar != null) {
                    ekbVar.a(new HashSet(hashSet));
                }
                sjbVar.h(true);
                return;
            case 1:
                yjb yjbVar2 = sjbVar.a0;
                int i = yjb.T1;
                yjbVar2.B0(new wjb(5, yjbVar2.a, (ArrayList) obj), new se8(yjbVar2, (byte) 1), false);
                return;
            case 2:
                yjb yjbVar3 = sjbVar.a0;
                HashSet hashSet2 = yjbVar3.q1;
                hashSet2.add(Integer.valueOf(((vfb) obj).a));
                sjbVar.h(true);
                ekb ekbVar2 = yjbVar3.N1;
                if (ekbVar2 != null) {
                    ekbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                sjbVar.J = str;
                sjbVar.h(false);
                return;
        }
    }
}
