package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jhb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public jhb(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 2;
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
                ((vhb) obj4).j(i, (nhb) obj3, (lp3) obj2, ((String[]) obj)[0]);
                return;
            case 1:
                jub jubVar = (jub) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                uo6 uo6Var = (uo6) obj2;
                uo6 uo6Var2 = (uo6) obj;
                ArrayList arrayList2 = jubVar.o;
                uo6 uo6Var3 = jubVar.i;
                uo6 uo6Var4 = jubVar.h;
                ArrayList arrayList3 = jubVar.g;
                if (i == jubVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    uo6Var4.b();
                    for (int i2 = 0; i2 < uo6Var.m(); i2++) {
                        uo6Var4.k(uo6Var.j(i2), (TLRPC.User) uo6Var.n(i2));
                    }
                    uo6Var3.b();
                    for (int i3 = 0; i3 < uo6Var2.m(); i3++) {
                        uo6Var3.k(uo6Var2.j(i3), (TLRPC.Chat) uo6Var2.n(i3));
                    }
                    jubVar.e = true;
                    jubVar.f = false;
                    if (jubVar.d == 0 && !arrayList3.isEmpty()) {
                        jubVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        gub gubVar = (gub) arrayList4.get(i4);
                        jubVar.c(gubVar.a, gubVar.b);
                    }
                    return;
                }
                return;
            case 2:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                return;
            default:
                ad0 ad0Var = (ad0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                ad0Var.q(user);
                ((mf0) obj).g(user, ad0Var);
                return;
        }
    }

    public jhb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
