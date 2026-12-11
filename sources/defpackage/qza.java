package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qza implements xkc {
    public final byte a;
    public final d3b b;

    public qza(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                d3bVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    d3bVar.M0 = true;
                }
                d3bVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    d3bVar.getClass();
                    return;
                }
                d3bVar.m3 = stargiftupgradepreview.sample_attributes;
                d3bVar.n3 = stargiftupgradepreview.prices;
                d3bVar.o3 = stargiftupgradepreview.next_prices;
                d3bVar.b2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                d3bVar.H2 = false;
                d3bVar.I2 = true;
                if (savedStarGift != null) {
                    d3bVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    ca7 ca7Var = d3bVar.B2;
                    if (ca7Var != null && (message = ca7Var.k) != null) {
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
                        d3bVar.i2(ca7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
