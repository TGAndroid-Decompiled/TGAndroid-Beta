package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dpb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public dpb(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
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
                ((ppb) obj4).j(i, (hpb) obj3, (re3) obj2, ((String[]) obj)[0]);
                return;
            case 1:
                k2c k2cVar = (k2c) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                cu6 cu6Var = (cu6) obj2;
                cu6 cu6Var2 = (cu6) obj;
                ArrayList arrayList2 = k2cVar.o;
                cu6 cu6Var3 = k2cVar.i;
                cu6 cu6Var4 = k2cVar.h;
                ArrayList arrayList3 = k2cVar.g;
                if (i == k2cVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    cu6Var4.b();
                    for (int i2 = 0; i2 < cu6Var.m(); i2++) {
                        cu6Var4.k(cu6Var.j(i2), (TLRPC.User) cu6Var.n(i2));
                    }
                    cu6Var3.b();
                    for (int i3 = 0; i3 < cu6Var2.m(); i3++) {
                        cu6Var3.k(cu6Var2.j(i3), (TLRPC.Chat) cu6Var2.n(i3));
                    }
                    k2cVar.e = true;
                    k2cVar.f = false;
                    if (k2cVar.d == 0 && !arrayList3.isEmpty()) {
                        k2cVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        i2c i2cVar = (i2c) arrayList4.get(i4);
                        k2cVar.c(i2cVar.a, i2cVar.b);
                    }
                    return;
                }
                return;
            case 2:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                return;
            default:
                ld0 ld0Var = (ld0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                ld0Var.q(user);
                ((xf0) obj).g(user, ld0Var);
                return;
        }
    }

    public dpb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
