package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
public final class uh7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public uh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj2;
                String str = (String) obj;
                if (emb.d(hqb.boolTrue, tLObject)) {
                    if (y21.a) {
                        tg4.b("account " + gj7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    gj7Var.getUserConfig().d = true;
                    fna.f = str;
                    fna.e = i2;
                    gj7Var.getUserConfig().u(false);
                }
                nm.h3(new sd7(gj7Var, (byte) 2));
                return;
            case 1:
                tub tubVar = (tub) obj2;
                d8f d8fVar = (d8f) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        ckc ckcVar = (ckc) vector.objects.get(i);
                        arrayList.add(ckcVar);
                        String str2 = ckcVar.store_product;
                        if (str2 != null) {
                            ?? obj3 = new Object();
                            obj3.b = "inapp";
                            obj3.a = str2;
                            arrayList2.add(obj3.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && mp0.j()) {
                        ck0.h().o(arrayList2, new no(arrayList, tubVar, i3, d8fVar));
                        return;
                    } else {
                        nm.h3(new fp0(tubVar, i3, arrayList, d8fVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                nm.h3(new qv6((e) ((ta1) obj2), tLObject, this.b, (Object) ((qzc) obj), (byte) 9));
                return;
            case 3:
                nm.h3(new qd7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                i5a i5aVar = (i5a) obj2;
                i5aVar.getClass();
                nm.h3(new qv6((jf9) i5aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                nm.h3(new pe4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                zf4 zf4Var = (zf4) obj2;
                yf4 yf4Var = (yf4) obj;
                zf4Var.y0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (zf4Var.p0 == null) {
                            zf4Var.p0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            o0c o0cVar = (o0c) vector2.objects.get(i);
                            zf4Var.p0.put(Long.valueOf(o0cVar.offset), o0cVar);
                            i++;
                        }
                    }
                    zf4Var.s(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        zf4Var.j(0, false);
                        return;
                    }
                    zf4Var.t0 = false;
                    zf4Var.e(yf4Var, false, false);
                    zf4Var.s(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                nm.h3(new qv6((e) obj2, tLObject, this.b, (Object) ((d8f) obj), (byte) 24));
                return;
            case 8:
                nm.h3(new qv6((jf9) ((sl5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                sy6 sy6Var = (sy6) obj2;
                d8f d8fVar2 = (d8f) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    sy6Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), sy6.t(arrayList3), new gp0(d8fVar2, (byte) 7));
                    return;
                }
                sy6Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new gp0(d8fVar2, (byte) 8));
                return;
            case 10:
                nm.h3(new ua6((gj7) obj2, tLObject, this.b, (ji7) obj, (byte) 10));
                return;
            case 11:
                nm.h3(new ua6(tLObject, this.b, (mud) obj2, (nu7) obj, (byte) 13));
                return;
            case 12:
                nm.h3(new ua6((dl9) obj2, this.b, tLObject, (String) obj, (byte) 25));
                return;
            case 13:
                nm.h3(new yma((ana) obj2, this.b, tLObject, (String) obj, (byte) 0));
                return;
            case 14:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public uh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
