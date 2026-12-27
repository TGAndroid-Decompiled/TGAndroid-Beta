package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class pab implements qhe {
    public final byte a;
    public final geb b;

    public pab(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                gebVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    gebVar.P0 = true;
                }
                gebVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    gebVar.getClass();
                    return;
                }
                gebVar.s3 = stargiftupgradepreview.sample_attributes;
                gebVar.t3 = stargiftupgradepreview.prices;
                gebVar.u3 = stargiftupgradepreview.next_prices;
                gebVar.e2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                gebVar.K2 = false;
                gebVar.L2 = true;
                if (savedStarGift != null) {
                    gebVar.q3 = Boolean.valueOf(savedStarGift.unsaved);
                    vh7 vh7Var = gebVar.E2;
                    if (vh7Var != null && (message = vh7Var.k) != null) {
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
                        gebVar.l2(vh7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
