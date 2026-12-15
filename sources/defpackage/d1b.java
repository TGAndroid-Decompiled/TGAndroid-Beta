package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class d1b implements xmc {
    public final byte a;
    public final s4b b;

    public d1b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                s4bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    s4bVar.M0 = true;
                }
                s4bVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    s4bVar.getClass();
                    return;
                }
                s4bVar.m3 = stargiftupgradepreview.sample_attributes;
                s4bVar.n3 = stargiftupgradepreview.prices;
                s4bVar.o3 = stargiftupgradepreview.next_prices;
                s4bVar.b2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                s4bVar.H2 = false;
                s4bVar.I2 = true;
                if (savedStarGift != null) {
                    s4bVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    ab7 ab7Var = s4bVar.B2;
                    if (ab7Var != null && (message = ab7Var.k) != null) {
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
                        s4bVar.h2(ab7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
