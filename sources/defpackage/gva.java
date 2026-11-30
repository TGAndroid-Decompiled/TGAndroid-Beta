package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class gva implements ngc {
    public final byte a;
    public final sya b;

    public gva(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                syaVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    syaVar.O0 = true;
                }
                syaVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    syaVar.getClass();
                    return;
                }
                syaVar.m3 = stargiftupgradepreview.sample_attributes;
                syaVar.n3 = stargiftupgradepreview.prices;
                syaVar.o3 = stargiftupgradepreview.next_prices;
                syaVar.f2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                syaVar.I2 = false;
                syaVar.J2 = true;
                if (savedStarGift != null) {
                    syaVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    a77 a77Var = syaVar.C2;
                    if (a77Var != null && (message = a77Var.k) != null) {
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
                        syaVar.m2(a77Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
