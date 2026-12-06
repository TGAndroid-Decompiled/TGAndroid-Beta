package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class srb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public srb(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.c = voIPService;
        this.d = tLObject;
        this.b = i;
        this.e = str;
        this.f = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        int i = this.b;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                vrb vrbVar = (vrb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                qm6 qm6Var = (qm6) obj2;
                qm6 qm6Var2 = (qm6) obj;
                ArrayList arrayList2 = vrbVar.o;
                qm6 qm6Var3 = vrbVar.i;
                qm6 qm6Var4 = vrbVar.h;
                ArrayList arrayList3 = vrbVar.g;
                if (i == vrbVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    qm6Var4.b();
                    for (int i2 = 0; i2 < qm6Var.m(); i2++) {
                        qm6Var4.k(qm6Var.j(i2), (TLRPC.User) qm6Var.n(i2));
                    }
                    qm6Var3.b();
                    for (int i3 = 0; i3 < qm6Var2.m(); i3++) {
                        qm6Var3.k(qm6Var2.j(i3), (TLRPC.Chat) qm6Var2.n(i3));
                    }
                    vrbVar.e = true;
                    vrbVar.f = false;
                    if (vrbVar.d == 0 && !arrayList3.isEmpty()) {
                        vrbVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        trb trbVar = (trb) arrayList4.get(i4);
                        vrbVar.c(trbVar.a, trbVar.b);
                    }
                    return;
                }
                return;
            case 1:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                return;
            default:
                uc0 uc0Var = (uc0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                uc0Var.q(user);
                ((gf0) obj).g(user, uc0Var);
                return;
        }
    }

    public srb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
