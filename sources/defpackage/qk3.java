package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class qk3 extends r8a {
    public final h8a[] f2;
    public final xl3 g2;

    public qk3(xl3 xl3Var, xl3 xl3Var2, Activity activity, Integer num, nvb nvbVar, h8a[] h8aVarArr) {
        super(xl3Var2, activity, true, num, 0, nvbVar);
        this.g2 = xl3Var;
        this.f2 = h8aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (x4b.v(i, false).k(tL_starGiftUnique.id) != null && qh7.e1().getInt("statusgiftpage", 0) < 2) {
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
        nvb nvbVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        h8a[] h8aVarArr = this.f2;
        xl3 xl3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) xl3Var).currentAccount;
            TL_stars.SavedStarGift k = x4b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && qh7.e1().getInt("statusgiftpage", 0) < 2) {
                qh7.e1().edit().putInt("statusgiftpage", qh7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) xl3Var).currentAccount;
                i3 = ((e) xl3Var).currentAccount;
                long e = uic.h(i3).e();
                nvbVar = ((e) xl3Var).resourceProvider;
                m2b m2bVar = new m2b(context, i2, e, nvbVar, null);
                m2bVar.i2(k, null);
                m2bVar.n2();
                m2bVar.show();
                h8a h8aVar = h8aVarArr[0];
                if (h8aVar != null) {
                    xl3Var.N0 = null;
                    h8aVar.dismiss();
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
        xl3Var.getMessagesController().w5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            rn rnVar = xl3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            rnVar.a(obj);
        }
        h8a h8aVar2 = h8aVarArr[0];
        if (h8aVar2 != null) {
            xl3Var.N0 = null;
            h8aVar2.dismiss();
        }
    }
}
