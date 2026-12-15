package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class hl3 extends naa {
    public final caa[] f2;
    public final om3 g2;

    public hl3(om3 om3Var, om3 om3Var2, Activity activity, Integer num, ayb aybVar, caa[] caaVarArr) {
        super(om3Var2, activity, true, num, 0, aybVar);
        this.g2 = om3Var;
        this.f2 = caaVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (e7b.v(i, false).k(tL_starGiftUnique.id) != null && mj7.e1().getInt("statusgiftpage", 0) < 2) {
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
        ayb aybVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        caa[] caaVarArr = this.f2;
        om3 om3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) om3Var).currentAccount;
            TL_stars.SavedStarGift k = e7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && mj7.e1().getInt("statusgiftpage", 0) < 2) {
                mj7.e1().edit().putInt("statusgiftpage", mj7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) om3Var).currentAccount;
                i3 = ((e) om3Var).currentAccount;
                long e = glc.h(i3).e();
                aybVar = ((e) om3Var).resourceProvider;
                t4b t4bVar = new t4b(context, i2, e, aybVar, null);
                t4bVar.j2(k, null);
                t4bVar.p2();
                t4bVar.show();
                caa caaVar = caaVarArr[0];
                if (caaVar != null) {
                    om3Var.N0 = null;
                    caaVar.dismiss();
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
        om3Var.getMessagesController().w5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            yn ynVar = om3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            ynVar.a(obj);
        }
        caa caaVar2 = caaVarArr[0];
        if (caaVar2 != null) {
            om3Var.N0 = null;
            caaVar2.dismiss();
        }
    }
}
