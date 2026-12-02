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
public final class lf7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public lf7(xq7 xq7Var, uq7 uq7Var, int i) {
        this.a = (byte) 11;
        this.c = xq7Var;
        this.d = uq7Var;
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
                zg7 zg7Var = (zg7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (d21.a) {
                        ve4.b("account " + zg7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    zg7Var.getUserConfig().d = true;
                    mka.f = str;
                    mka.e = i2;
                    zg7Var.getUserConfig().u(false);
                }
                ol.d3(new te7(zg7Var, (byte) 18));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                qic qicVar = (qic) obj;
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
                        aj0.h().o(arrayList2, new mn(arrayList, chat, i3, qicVar));
                        return;
                    } else {
                        ol.d3(new do0(chat, i3, arrayList, qicVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                ol.d3(new et6((e) ((ca1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                ol.d3(new ob7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                s2a s2aVar = (s2a) obj2;
                s2aVar.getClass();
                ol.d3(new et6((lc9) s2aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                ol.d3(new rc4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                ae4 ae4Var = (ae4) obj2;
                zd4 zd4Var = (zd4) obj;
                ae4Var.z0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (ae4Var.q0 == null) {
                            ae4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            ae4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    ae4Var.q(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        ae4Var.h(0, false);
                        return;
                    }
                    ae4Var.u0 = false;
                    ae4Var.c(zd4Var, false, false);
                    ae4Var.q(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                ol.d3(new et6((e) obj2, tLObject, this.b, (Object) ((qic) obj), (byte) 24));
                return;
            case 8:
                ol.d3(new et6((lc9) ((yi5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                hw6 hw6Var = (hw6) obj2;
                qic qicVar2 = (qic) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    hw6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), hw6.s(arrayList3), new go0(qicVar2, (byte) 7));
                    return;
                }
                hw6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new go0(qicVar2, (byte) 8));
                return;
            case 10:
                ol.d3(new v76((zg7) obj2, tLObject, this.b, (cg7) obj, (byte) 11));
                return;
            case 11:
                ol.d3(new v76((xq7) obj2, (uq7) obj, this.b, tLObject, (byte) 13));
                return;
            case 12:
                ol.d3(new v76((hka) obj2, this.b, tLObject, (String) obj, (byte) 29));
                return;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public lf7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public lf7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
