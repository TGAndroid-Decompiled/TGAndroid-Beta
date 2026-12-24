package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class b3b implements cqc {
    public final byte a;
    public final o6b b;

    public b3b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                o6bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    o6bVar.M0 = true;
                }
                o6bVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    o6bVar.getClass();
                    return;
                }
                o6bVar.p3 = stargiftupgradepreview.sample_attributes;
                o6bVar.q3 = stargiftupgradepreview.prices;
                o6bVar.r3 = stargiftupgradepreview.next_prices;
                o6bVar.e2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                o6bVar.H2 = false;
                o6bVar.I2 = true;
                if (savedStarGift != null) {
                    o6bVar.n3 = Boolean.valueOf(savedStarGift.unsaved);
                    fc7 fc7Var = o6bVar.B2;
                    if (fc7Var != null && (message = fc7Var.k) != null) {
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
                        o6bVar.l2(fc7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
