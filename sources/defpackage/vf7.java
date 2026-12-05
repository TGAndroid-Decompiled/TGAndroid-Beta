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
public final class vf7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public vf7(lr7 lr7Var, hr7 hr7Var, int i) {
        this.a = (byte) 11;
        this.c = lr7Var;
        this.d = hr7Var;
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
                kh7 kh7Var = (kh7) obj2;
                String str = (String) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    if (e21.a) {
                        ef4.b("account " + kh7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    kh7Var.getUserConfig().d = true;
                    tla.f = str;
                    tla.e = i2;
                    kh7Var.getUserConfig().u(false);
                }
                pl.e3(new wc7(kh7Var, (byte) 10));
                return;
            case 1:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                fkc fkcVar = (fkc) obj;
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
                    if (!isEmpty && mo0.j()) {
                        bj0.h().o(arrayList2, new nn(arrayList, chat, i3, fkcVar));
                        return;
                    } else {
                        pl.e3(new eo0(chat, i3, arrayList, fkcVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                pl.e3(new pt6((e) ((da1) obj2), tLObject, this.b, (Object) ((TLRPC.User) obj), (byte) 9));
                return;
            case 3:
                pl.e3(new zb7(tLObject, this.b, (HashSet) obj2, tL_error, (e) obj, (byte) 6));
                return;
            case 4:
                z3a z3aVar = (z3a) obj2;
                z3aVar.getClass();
                pl.e3(new pt6((sd9) z3aVar, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                pl.e3(new bd4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, tL_error);
                return;
            case 6:
                je4 je4Var = (je4) obj2;
                ie4 ie4Var = (ie4) obj;
                je4Var.z0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (je4Var.q0 == null) {
                            je4Var.q0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector2.objects.get(i);
                            je4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                            i++;
                        }
                    }
                    je4Var.q(i2);
                    return;
                } else if (tL_error != null) {
                    if (!tL_error.text.equals("FILE_TOKEN_INVALID") && !tL_error.text.equals("REQUEST_TOKEN_INVALID")) {
                        je4Var.h(0, false);
                        return;
                    }
                    je4Var.u0 = false;
                    je4Var.c(ie4Var, false, false);
                    je4Var.q(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                pl.e3(new pt6((e) obj2, tLObject, this.b, (Object) ((fkc) obj), (byte) 24));
                return;
            case 8:
                pl.e3(new pt6((sd9) ((hj5) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                sw6 sw6Var = (sw6) obj2;
                fkc fkcVar2 = (fkc) obj;
                boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((TLRPC.TL_messages_stickerSet) tLObject);
                    sw6Var.B1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), sw6.s(arrayList3), new ho0(fkcVar2, (byte) 7));
                    return;
                }
                sw6Var.B1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new ho0(fkcVar2, (byte) 8));
                return;
            case 10:
                pl.e3(new g86((kh7) obj2, tLObject, this.b, (ng7) obj, (byte) 11));
                return;
            case 11:
                pl.e3(new g86((lr7) obj2, tLObject, (hr7) obj, this.b, (byte) 13));
                return;
            case 12:
                pl.e3(new g86((nla) obj2, this.b, tLObject, (String) obj, (byte) 29));
                return;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, tL_error);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, tL_error);
                return;
        }
    }

    public vf7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public vf7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
