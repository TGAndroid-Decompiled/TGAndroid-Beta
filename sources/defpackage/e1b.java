package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class e1b implements zmc {
    public final byte a;
    public final t4b b;

    public e1b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                t4bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    t4bVar.M0 = true;
                }
                t4bVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    t4bVar.getClass();
                    return;
                }
                t4bVar.m3 = stargiftupgradepreview.sample_attributes;
                t4bVar.n3 = stargiftupgradepreview.prices;
                t4bVar.o3 = stargiftupgradepreview.next_prices;
                t4bVar.b2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                t4bVar.H2 = false;
                t4bVar.I2 = true;
                if (savedStarGift != null) {
                    t4bVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    bb7 bb7Var = t4bVar.B2;
                    if (bb7Var != null && (message = bb7Var.k) != null) {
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
                        t4bVar.h2(bb7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
