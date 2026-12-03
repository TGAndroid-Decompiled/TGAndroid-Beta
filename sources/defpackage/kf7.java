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
public final class kf7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public kf7(wq7 wq7Var, tq7 tq7Var, int i) {
        this.a = (byte) 11;
        this.c = wq7Var;
        this.d = tq7Var;
        this.b = i;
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
                yg7 yg7Var = (yg7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (d21.a) {
                        ue4.b("account " + yg7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    yg7Var.getUserConfig().d = true;
                    lka.f = str;
                    lka.e = i2;
                    yg7Var.getUserConfig().u(false);
                }
                ol.d3(new se7(yg7Var, (byte) 18));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                pic picVar = (pic) obj;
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
                    if (!isEmpty && lo0.j()) {
                        aj0.h().o(arrayList2, new mn(arrayList, chat, i3, picVar));
                        return;
                    } else {
                        ol.d3(new do0(chat, i3, arrayList, picVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                ol.d3(new dt6((e) ((ca1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                ol.d3(new nb7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                r2a r2aVar = (r2a) obj2;
                r2aVar.getClass();
                ol.d3(new dt6((kc9) r2aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                ol.d3(new qc4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                zd4 zd4Var = (zd4) obj2;
                yd4 yd4Var = (yd4) obj;
                zd4Var.z0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (zd4Var.q0 == null) {
                            zd4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            zd4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    zd4Var.q(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        zd4Var.h(0, false);
                        return;
                    }
                    zd4Var.u0 = false;
                    zd4Var.c(yd4Var, false, false);
                    zd4Var.q(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                ol.d3(new dt6((e) obj2, tLObject, this.b, (Object) ((pic) obj), (byte) 24));
                return;
            case 8:
                ol.d3(new dt6((kc9) ((xi5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                gw6 gw6Var = (gw6) obj2;
                pic picVar2 = (pic) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    gw6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), gw6.s(arrayList3), new go0(picVar2, (byte) 7));
                    return;
                }
                gw6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new go0(picVar2, (byte) 8));
                return;
            case 10:
                ol.d3(new u76((yg7) obj2, tLObject, this.b, (bg7) obj, (byte) 11));
                return;
            case 11:
                ol.d3(new u76((wq7) obj2, (tq7) obj, this.b, tLObject, (byte) 13));
                return;
            case 12:
                ol.d3(new u76((gka) obj2, this.b, tLObject, (String) obj, (byte) 29));
                return;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public kf7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public kf7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
