package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class tj3 extends g4a {
    public final w3a[] f2;
    public final bl3 g2;

    public tj3(bl3 bl3Var, bl3 bl3Var2, Activity activity, Integer num, wqb wqbVar, w3a[] w3aVarArr) {
        super(bl3Var2, activity, true, num, 0, wqbVar);
        this.g2 = bl3Var;
        this.f2 = w3aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (e0b.v(i, false).k(tL_starGiftUnique.id) != null && ye7.f1().getInt("statusgiftpage", 0) < 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        wqb wqbVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        w3a[] w3aVarArr = this.f2;
        bl3 bl3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) bl3Var).currentAccount;
            TL_stars.SavedStarGift k = e0b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ye7.f1().getInt("statusgiftpage", 0) < 2) {
                ye7.f1().edit().putInt("statusgiftpage", ye7.f1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) bl3Var).currentAccount;
                i3 = ((e) bl3Var).currentAccount;
                long e = aec.h(i3).e();
                wqbVar = ((e) bl3Var).resourceProvider;
                sxa sxaVar = new sxa(context, i2, e, wqbVar, null);
                sxaVar.o2(k, null);
                sxaVar.t2();
                sxaVar.show();
                w3a w3aVar = w3aVarArr[0];
                if (w3aVar != null) {
                    bl3Var.N0 = null;
                    w3aVar.dismiss();
                    return;
                }
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
            tL_emojiStatusEmpty = tL_inputEmojiStatusCollectible;
            if (num != null) {
                tL_inputEmojiStatusCollectible.flags |= 1;
                tL_inputEmojiStatusCollectible.until = num.intValue();
                tL_emojiStatusEmpty = tL_inputEmojiStatusCollectible;
            }
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = l.longValue();
            tL_emojiStatusEmpty = tL_emojiStatus;
            if (num != null) {
                tL_emojiStatus.flags |= 1;
                tL_emojiStatus.until = num.intValue();
                tL_emojiStatusEmpty = tL_emojiStatus;
            }
        }
        bl3Var.getMessagesController().w5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            zn znVar = bl3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            znVar.a(obj);
        }
        w3a w3aVar2 = w3aVarArr[0];
        if (w3aVar2 != null) {
            bl3Var.N0 = null;
            w3aVar2.dismiss();
        }
    }
}
