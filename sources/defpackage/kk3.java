package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class kk3 extends g8a {
    public final w7a[] f2;
    public final rl3 g2;

    public kk3(rl3 rl3Var, rl3 rl3Var2, Activity activity, Integer num, hvb hvbVar, w7a[] w7aVarArr) {
        super(rl3Var2, activity, true, num, 0, hvbVar);
        this.g2 = rl3Var;
        this.f2 = w7aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (o4b.v(i, false).k(tL_starGiftUnique.id) != null && kh7.e1().getInt("statusgiftpage", 0) < 2) {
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
        hvb hvbVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        w7a[] w7aVarArr = this.f2;
        rl3 rl3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) rl3Var).currentAccount;
            TL_stars.SavedStarGift k = o4b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && kh7.e1().getInt("statusgiftpage", 0) < 2) {
                kh7.e1().edit().putInt("statusgiftpage", kh7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) rl3Var).currentAccount;
                i3 = ((e) rl3Var).currentAccount;
                long e = nic.h(i3).e();
                hvbVar = ((e) rl3Var).resourceProvider;
                d2b d2bVar = new d2b(context, i2, e, hvbVar, null);
                d2bVar.i2(k, null);
                d2bVar.n2();
                d2bVar.show();
                w7a w7aVar = w7aVarArr[0];
                if (w7aVar != null) {
                    rl3Var.N0 = null;
                    w7aVar.dismiss();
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
        rl3Var.getMessagesController().w5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            mn mnVar = rl3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            mnVar.a(obj);
        }
        w7a w7aVar2 = w7aVarArr[0];
        if (w7aVar2 != null) {
            rl3Var.N0 = null;
            w7aVar2.dismiss();
        }
    }
}
