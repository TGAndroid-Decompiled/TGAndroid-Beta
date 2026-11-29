package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class hua implements rfc {
    public final byte a;
    public final sxa b;

    public hua(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                sxaVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    sxaVar.O0 = true;
                }
                sxaVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    sxaVar.getClass();
                    return;
                }
                sxaVar.m3 = stargiftupgradepreview.sample_attributes;
                sxaVar.n3 = stargiftupgradepreview.prices;
                sxaVar.o3 = stargiftupgradepreview.next_prices;
                sxaVar.f2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                sxaVar.I2 = false;
                sxaVar.J2 = true;
                if (savedStarGift != null) {
                    sxaVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    s67 s67Var = sxaVar.C2;
                    if (s67Var != null && (message = s67Var.k) != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                            boolean z = tL_messageActionStarGiftUnique.saved;
                            boolean z2 = !savedStarGift.unsaved;
                            if (z != z2) {
                                tL_messageActionStarGiftUnique.saved = z2;
                            } else {
                                return;
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                            boolean z3 = tL_messageActionStarGift.saved;
                            boolean z4 = !savedStarGift.unsaved;
                            if (z3 != z4) {
                                tL_messageActionStarGift.saved = z4;
                            } else {
                                return;
                            }
                        }
                        sxaVar.m2(s67Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
