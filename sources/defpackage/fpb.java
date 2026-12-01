package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fpb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fpb(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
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
                ipb ipbVar = (ipb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                fl6 fl6Var = (fl6) obj2;
                fl6 fl6Var2 = (fl6) obj;
                ArrayList arrayList2 = ipbVar.o;
                fl6 fl6Var3 = ipbVar.i;
                fl6 fl6Var4 = ipbVar.h;
                ArrayList arrayList3 = ipbVar.g;
                if (i == ipbVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    fl6Var4.b();
                    for (int i2 = 0; i2 < fl6Var.m(); i2++) {
                        fl6Var4.k(fl6Var.j(i2), (TLRPC.User) fl6Var.n(i2));
                    }
                    fl6Var3.b();
                    for (int i3 = 0; i3 < fl6Var2.m(); i3++) {
                        fl6Var3.k(fl6Var2.j(i3), (TLRPC.Chat) fl6Var2.n(i3));
                    }
                    ipbVar.e = true;
                    ipbVar.f = false;
                    if (ipbVar.d == 0 && !arrayList3.isEmpty()) {
                        ipbVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        gpb gpbVar = (gpb) arrayList4.get(i4);
                        ipbVar.c(gpbVar.a, gpbVar.b);
                    }
                    return;
                }
                return;
            case 1:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                return;
            default:
                bc0 bc0Var = (bc0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                bc0Var.q(user);
                ((ne0) obj).g(user, bc0Var);
                return;
        }
    }

    public fpb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
