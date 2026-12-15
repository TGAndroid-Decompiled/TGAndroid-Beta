package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class g1b implements cnc {
    public final byte a;
    public final v4b b;

    public g1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                v4bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    v4bVar.M0 = true;
                }
                v4bVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    v4bVar.getClass();
                    return;
                }
                v4bVar.m3 = stargiftupgradepreview.sample_attributes;
                v4bVar.n3 = stargiftupgradepreview.prices;
                v4bVar.o3 = stargiftupgradepreview.next_prices;
                v4bVar.b2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                v4bVar.H2 = false;
                v4bVar.I2 = true;
                if (savedStarGift != null) {
                    v4bVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    db7 db7Var = v4bVar.B2;
                    if (db7Var != null && (message = db7Var.k) != null) {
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
                        v4bVar.h2(db7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
