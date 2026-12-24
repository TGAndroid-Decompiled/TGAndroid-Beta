package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.ui.ActionBar.e;
public final class ap7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ap7(int i, Object obj, Object obj2, byte b) {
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
                pq7 pq7Var = (pq7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (g41.a) {
                        tk4.b("account " + pq7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    pq7Var.getUserConfig().d = true;
                    yxa.f = str;
                    yxa.e = i2;
                    pq7Var.getUserConfig().u(false);
                }
                cn.g3(new cm7(pq7Var, (byte) 2));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                kyc kycVar = (kyc) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) vector.objects.get(i);
                        arrayList.add(tL_premiumGiftCodeOption);
                        String str2 = tL_premiumGiftCodeOption.store_product;
                        if (str2 != null) {
                            z53 z53Var = new z53();
                            z53Var.c = "inapp";
                            z53Var.b = str2;
                            arrayList2.add(z53Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && nq0.j()) {
                        yk0.h().o(arrayList2, new cp(arrayList, chat, i3, kycVar));
                        return;
                    } else {
                        cn.g3(new fq0(chat, i3, arrayList, kycVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                cn.g3(new u27((e) ((gc1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                cn.g3(new fl7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                lfa lfaVar = (lfa) obj2;
                lfaVar.getClass();
                cn.g3(new u27((to9) lfaVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                cn.g3(new pi4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                yj4 yj4Var = (yj4) obj2;
                xj4 xj4Var = (xj4) obj;
                yj4Var.A0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (yj4Var.r0 == null) {
                            yj4Var.r0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            yj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    yj4Var.q(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        yj4Var.h(0, false);
                        return;
                    }
                    yj4Var.v0 = false;
                    yj4Var.c(xj4Var, false, false);
                    yj4Var.q(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                cn.g3(new u27((e) obj2, tLObject, this.b, (Object) ((kyc) obj), (byte) 24));
                return;
            case 8:
                cn.g3(new u27((to9) ((pr5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                x57 x57Var = (x57) obj2;
                kyc kycVar2 = (kyc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    x57Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), x57.t(arrayList3), new iq0(kycVar2, (byte) 7));
                    return;
                }
                x57Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new iq0(kycVar2, (byte) 8));
                return;
            case 10:
                cn.g3(new dh6((pq7) obj2, tLObject, this.b, (rp7) obj, (byte) 11));
                return;
            case 11:
                cn.g3(new dh6(tLObject, this.b, (TLMethod_feed_setInterestCategories) obj2, (y18) obj, (byte) 13));
                return;
            case 12:
                cn.g3(new dh6((pu9) obj2, this.b, tLObject, (String) obj, (byte) 25));
                return;
            case 13:
                cn.g3(new qxa((txa) obj2, this.b, tLObject, (String) obj, (byte) 0));
                return;
            case 14:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public ap7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
