package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class uk3 extends m9a {
    public final c9a[] f2;
    public final bm3 g2;

    public uk3(bm3 bm3Var, bm3 bm3Var2, Activity activity, Integer num, iwb iwbVar, c9a[] c9aVarArr) {
        super(bm3Var2, activity, true, num, 0, iwbVar);
        this.g2 = bm3Var;
        this.f2 = c9aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (s5b.v(i, false).k(tL_starGiftUnique.id) != null && xi7.e1().getInt("statusgiftpage", 0) < 2) {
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
        iwb iwbVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        c9a[] c9aVarArr = this.f2;
        bm3 bm3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) bm3Var).currentAccount;
            TL_stars.SavedStarGift k = s5b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && xi7.e1().getInt("statusgiftpage", 0) < 2) {
                xi7.e1().edit().putInt("statusgiftpage", xi7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) bm3Var).currentAccount;
                i3 = ((e) bm3Var).currentAccount;
                long e = njc.h(i3).e();
                iwbVar = ((e) bm3Var).resourceProvider;
                h3b h3bVar = new h3b(context, i2, e, iwbVar, null);
                h3bVar.i2(k, null);
                h3bVar.o2();
                h3bVar.show();
                c9a c9aVar = c9aVarArr[0];
                if (c9aVar != null) {
                    bm3Var.N0 = null;
                    c9aVar.dismiss();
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
        bm3Var.getMessagesController().w5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            yn ynVar = bm3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            ynVar.a(obj);
        }
        c9a c9aVar2 = c9aVarArr[0];
        if (c9aVar2 != null) {
            bm3Var.N0 = null;
            c9aVar2.dismiss();
        }
    }
}
