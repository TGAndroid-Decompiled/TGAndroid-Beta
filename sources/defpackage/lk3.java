package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class lk3 extends y6a {
    public final o6a[] f2;
    public final sl3 g2;

    public lk3(sl3 sl3Var, sl3 sl3Var2, Activity activity, Integer num, stb stbVar, o6a[] o6aVarArr) {
        super(sl3Var2, activity, true, num, 0, stbVar);
        this.g2 = sl3Var;
        this.f2 = o6aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (c3b.v(i, false).k(tL_starGiftUnique.id) != null && ah7.e1().getInt("statusgiftpage", 0) < 2) {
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
        stb stbVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        o6a[] o6aVarArr = this.f2;
        sl3 sl3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) sl3Var).currentAccount;
            TL_stars.SavedStarGift k = c3b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ah7.e1().getInt("statusgiftpage", 0) < 2) {
                ah7.e1().edit().putInt("statusgiftpage", ah7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) sl3Var).currentAccount;
                i3 = ((e) sl3Var).currentAccount;
                long e = ygc.h(i3).e();
                stbVar = ((e) sl3Var).resourceProvider;
                q0b q0bVar = new q0b(context, i2, e, stbVar, null);
                q0bVar.i2(k, null);
                q0bVar.n2();
                q0bVar.show();
                o6a o6aVar = o6aVarArr[0];
                if (o6aVar != null) {
                    sl3Var.N0 = null;
                    o6aVar.dismiss();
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
        sl3Var.getMessagesController().w5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            mn mnVar = sl3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            mnVar.a(obj);
        }
        o6a o6aVar2 = o6aVarArr[0];
        if (o6aVar2 != null) {
            sl3Var.N0 = null;
            o6aVar2.dismiss();
        }
    }
}
