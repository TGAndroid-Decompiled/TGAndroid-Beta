package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class jtb implements kyc {
    public final byte a;
    public final rtb b;

    public jtb(rtb rtbVar, byte b) {
        this.a = b;
        this.b = rtbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rtb rtbVar = this.b;
        switch (b) {
            case 0:
                wtb wtbVar = rtbVar.d0;
                wtbVar.l1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = wtbVar.t1;
                hashSet.clear();
                if (wtbVar.D1 && wtbVar.z1) {
                    wtbVar.z1 = false;
                }
                kyc kycVar = wtbVar.P1;
                if (kycVar != null) {
                    kycVar.a(wtbVar.l1);
                }
                dub dubVar = wtbVar.Q1;
                if (dubVar != null) {
                    dubVar.a(new HashSet(hashSet));
                }
                rtbVar.h(true);
                return;
            case 1:
                wtb wtbVar2 = rtbVar.d0;
                int i = wtb.W1;
                wtbVar2.C0(new utb(5, wtbVar2.a, (ArrayList) obj), new xm8(wtbVar2, (byte) 1), false);
                return;
            case 2:
                wtb wtbVar3 = rtbVar.d0;
                HashSet hashSet2 = wtbVar3.t1;
                hashSet2.add(Integer.valueOf(((npb) obj).a));
                rtbVar.h(true);
                dub dubVar2 = wtbVar3.Q1;
                if (dubVar2 != null) {
                    dubVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                rtbVar.M = str;
                rtbVar.h(false);
                return;
        }
    }
}
