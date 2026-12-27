package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ctb implements qhe {
    public final byte a;
    public final ktb b;

    public ctb(ktb ktbVar, byte b) {
        this.a = b;
        this.b = ktbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ktb ktbVar = this.b;
        switch (b) {
            case 0:
                ptb ptbVar = ktbVar.d0;
                ptbVar.l1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = ptbVar.t1;
                hashSet.clear();
                if (ptbVar.D1 && ptbVar.z1) {
                    ptbVar.z1 = false;
                }
                qhe qheVar = ptbVar.P1;
                if (qheVar != null) {
                    qheVar.a(ptbVar.l1);
                }
                vtb vtbVar = ptbVar.Q1;
                if (vtbVar != null) {
                    vtbVar.a(new HashSet(hashSet));
                }
                ktbVar.h(true);
                return;
            case 1:
                ptb ptbVar2 = ktbVar.d0;
                int i = ptb.W1;
                ptbVar2.C0(new ntb(5, ptbVar2.a, (ArrayList) obj), new tm8(ptbVar2, (byte) 1), false);
                return;
            case 2:
                ptb ptbVar3 = ktbVar.d0;
                HashSet hashSet2 = ptbVar3.t1;
                hashSet2.add(Integer.valueOf(((gpb) obj).a));
                ktbVar.h(true);
                vtb vtbVar2 = ptbVar3.Q1;
                if (vtbVar2 != null) {
                    vtbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                ktbVar.M = str;
                ktbVar.h(false);
                return;
        }
    }
}
