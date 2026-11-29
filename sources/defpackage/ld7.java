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
public final class ld7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ld7(int i, Object obj, Object obj2, byte b) {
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
                ye7 ye7Var = (ye7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (f21.a) {
                        fd4.b("account " + ye7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    ye7Var.getUserConfig().d = true;
                    rha.f = str;
                    rha.e = i2;
                    ye7Var.getUserConfig().u(false);
                }
                hm.c3(new tc7(ye7Var, (byte) 18));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                rfc rfcVar = (rfc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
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
                    if (!isEmpty && oo0.j()) {
                        dj0.h().o(arrayList2, new ao(arrayList, chat, i3, rfcVar));
                        return;
                    } else {
                        hm.c3(new go0(chat, i3, arrayList, rfcVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                hm.c3(new er6((e) ((ea1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                hm.c3(new o97(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                a0a a0aVar = (a0a) obj2;
                a0aVar.getClass();
                hm.c3(new er6((t99) a0aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                hm.c3(new cb4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                kc4 kc4Var = (kc4) obj2;
                jc4 jc4Var = (jc4) obj;
                kc4Var.z0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (kc4Var.q0 == null) {
                            kc4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            kc4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    kc4Var.q(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        kc4Var.h(0, false);
                        return;
                    }
                    kc4Var.u0 = false;
                    kc4Var.c(jc4Var, false, false);
                    kc4Var.q(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                hm.c3(new er6((e) obj2, tLObject, this.b, (Object) ((rfc) obj), (byte) 24));
                return;
            case 8:
                hm.c3(new er6((t99) ((xg5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                iu6 iu6Var = (iu6) obj2;
                rfc rfcVar2 = (rfc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    iu6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), iu6.s(arrayList3), new jo0(rfcVar2, (byte) 7));
                    return;
                }
                iu6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new jo0(rfcVar2, (byte) 8));
                return;
            case 10:
                hm.c3(new v56((ye7) obj2, tLObject, this.b, (be7) obj, (byte) 11));
                return;
            case 11:
                hm.c3(new v56((mha) obj2, this.b, tLObject, (String) obj, (byte) 29));
                return;
            case 12:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public ld7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
