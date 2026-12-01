package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class rj3 extends i6a {
    public final y5a[] f2;
    public final yk3 g2;

    public rj3(yk3 yk3Var, yk3 yk3Var2, Activity activity, Integer num, atb atbVar, y5a[] y5aVarArr) {
        super(yk3Var2, activity, true, num, 0, atbVar);
        this.g2 = yk3Var;
        this.f2 = y5aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (j2b.v(i, false).k(tL_starGiftUnique.id) != null && fg7.e1().getInt("statusgiftpage", 0) < 2) {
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
        atb atbVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        y5a[] y5aVarArr = this.f2;
        yk3 yk3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) yk3Var).currentAccount;
            TL_stars.SavedStarGift k = j2b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && fg7.e1().getInt("statusgiftpage", 0) < 2) {
                fg7.e1().edit().putInt("statusgiftpage", fg7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) yk3Var).currentAccount;
                i3 = ((e) yk3Var).currentAccount;
                long e = dgc.h(i3).e();
                atbVar = ((e) yk3Var).resourceProvider;
                xza xzaVar = new xza(context, i2, e, atbVar, null);
                xzaVar.i2(k, null);
                xzaVar.n2();
                xzaVar.show();
                y5a y5aVar = y5aVarArr[0];
                if (y5aVar != null) {
                    yk3Var.N0 = null;
                    y5aVar.dismiss();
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
        yk3Var.getMessagesController().v5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            ym ymVar = yk3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            ymVar.a(obj);
        }
        y5a y5aVar2 = y5aVarArr[0];
        if (y5aVar2 != null) {
            yk3Var.N0 = null;
            y5aVar2.dismiss();
        }
    }
}
