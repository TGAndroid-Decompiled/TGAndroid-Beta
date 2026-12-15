package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class a1b implements qmc {
    public final byte a;
    public final p4b b;

    public a1b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                p4bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    p4bVar.M0 = true;
                }
                p4bVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    p4bVar.getClass();
                    return;
                }
                p4bVar.m3 = stargiftupgradepreview.sample_attributes;
                p4bVar.n3 = stargiftupgradepreview.prices;
                p4bVar.o3 = stargiftupgradepreview.next_prices;
                p4bVar.b2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                p4bVar.H2 = false;
                p4bVar.I2 = true;
                if (savedStarGift != null) {
                    p4bVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    xa7 xa7Var = p4bVar.B2;
                    if (xa7Var != null && (message = xa7Var.k) != null) {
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
                        p4bVar.h2(xa7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
