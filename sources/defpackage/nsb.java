package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nsb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public nsb(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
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
                rsb rsbVar = (rsb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                wn6 wn6Var = (wn6) obj2;
                wn6 wn6Var2 = (wn6) obj;
                ArrayList arrayList2 = rsbVar.o;
                wn6 wn6Var3 = rsbVar.i;
                wn6 wn6Var4 = rsbVar.h;
                ArrayList arrayList3 = rsbVar.g;
                if (i == rsbVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    wn6Var4.b();
                    for (int i2 = 0; i2 < wn6Var.m(); i2++) {
                        wn6Var4.k(wn6Var.j(i2), (TLRPC.User) wn6Var.n(i2));
                    }
                    wn6Var3.b();
                    for (int i3 = 0; i3 < wn6Var2.m(); i3++) {
                        wn6Var3.k(wn6Var2.j(i3), (TLRPC.Chat) wn6Var2.n(i3));
                    }
                    rsbVar.e = true;
                    rsbVar.f = false;
                    if (rsbVar.d == 0 && !arrayList3.isEmpty()) {
                        rsbVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        osb osbVar = (osb) arrayList4.get(i4);
                        rsbVar.c(osbVar.a, osbVar.b);
                    }
                    return;
                }
                return;
            case 1:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                return;
            default:
                zc0 zc0Var = (zc0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                zc0Var.q(user);
                ((lf0) obj).g(user, zc0Var);
                return;
        }
    }

    public nsb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
