package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class bza implements mkc {
    public final byte a;
    public final m2b b;

    public bza(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                m2bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    m2bVar.M0 = true;
                }
                m2bVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    m2bVar.getClass();
                    return;
                }
                m2bVar.i3 = stargiftupgradepreview.sample_attributes;
                m2bVar.j3 = stargiftupgradepreview.prices;
                m2bVar.k3 = stargiftupgradepreview.next_prices;
                m2bVar.Z1();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                m2bVar.E2 = false;
                m2bVar.F2 = true;
                if (savedStarGift != null) {
                    m2bVar.g3 = Boolean.valueOf(savedStarGift.unsaved);
                    k97 k97Var = m2bVar.y2;
                    if (k97Var != null && (message = k97Var.k) != null) {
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
                        m2bVar.g2(k97Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
