package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class hwa implements phc {
    public final byte a;
    public final tza b;

    public hwa(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                tzaVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    tzaVar.M0 = true;
                }
                tzaVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    tzaVar.getClass();
                    return;
                }
                tzaVar.i3 = stargiftupgradepreview.sample_attributes;
                tzaVar.j3 = stargiftupgradepreview.prices;
                tzaVar.k3 = stargiftupgradepreview.next_prices;
                tzaVar.Z1();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                tzaVar.E2 = false;
                tzaVar.F2 = true;
                if (savedStarGift != null) {
                    tzaVar.g3 = Boolean.valueOf(savedStarGift.unsaved);
                    z77 z77Var = tzaVar.y2;
                    if (z77Var != null && (message = z77Var.k) != null) {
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
                        tzaVar.g2(z77Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
