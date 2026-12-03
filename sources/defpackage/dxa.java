package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class dxa implements pic {
    public final byte a;
    public final p0b b;

    public dxa(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                p0bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    p0bVar.M0 = true;
                }
                p0bVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    p0bVar.getClass();
                    return;
                }
                p0bVar.i3 = stargiftupgradepreview.sample_attributes;
                p0bVar.j3 = stargiftupgradepreview.prices;
                p0bVar.k3 = stargiftupgradepreview.next_prices;
                p0bVar.Z1();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                p0bVar.E2 = false;
                p0bVar.F2 = true;
                if (savedStarGift != null) {
                    p0bVar.g3 = Boolean.valueOf(savedStarGift.unsaved);
                    s87 s87Var = p0bVar.y2;
                    if (s87Var != null && (message = s87Var.k) != null) {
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
                        p0bVar.g2(s87Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
