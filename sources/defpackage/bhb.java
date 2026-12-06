package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class bhb implements mkc {
    public final byte a;
    public final jhb b;

    public bhb(jhb jhbVar, byte b) {
        this.a = b;
        this.b = jhbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jhb jhbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar = jhbVar.a0;
                ohbVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = ohbVar.q1;
                hashSet.clear();
                if (ohbVar.A1 && ohbVar.w1) {
                    ohbVar.w1 = false;
                }
                mkc mkcVar = ohbVar.M1;
                if (mkcVar != null) {
                    mkcVar.a(ohbVar.i1);
                }
                vhb vhbVar = ohbVar.N1;
                if (vhbVar != null) {
                    vhbVar.a(new HashSet(hashSet));
                }
                jhbVar.h(true);
                return;
            case 1:
                ohb ohbVar2 = jhbVar.a0;
                int i = ohb.T1;
                ohbVar2.B0(new mhb(5, ohbVar2.a, (ArrayList) obj), new rc8(ohbVar2, (byte) 1), false);
                return;
            case 2:
                ohb ohbVar3 = jhbVar.a0;
                HashSet hashSet2 = ohbVar3.q1;
                hashSet2.add(Integer.valueOf(((pdb) obj).a));
                jhbVar.h(true);
                vhb vhbVar2 = ohbVar3.N1;
                if (vhbVar2 != null) {
                    vhbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                jhbVar.J = str;
                jhbVar.h(false);
                return;
        }
    }
}
