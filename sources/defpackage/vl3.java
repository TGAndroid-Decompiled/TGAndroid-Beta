package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class vl3 extends qba {
    public final hba[] i2;
    public final an3 j2;

    public vl3(an3 an3Var, an3 an3Var2, Activity activity, Integer num, ule uleVar, hba[] hbaVarArr) {
        super(an3Var2, activity, true, num, 0, uleVar);
        this.j2 = an3Var;
        this.i2 = hbaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.j2).currentAccount;
            if (h7b.v(i, false).k(tL_starGiftUnique.id) != null && mk7.g1().getInt("statusgiftpage", 0) < 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        ule uleVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        hba[] hbaVarArr = this.i2;
        an3 an3Var = this.j2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) an3Var).currentAccount;
            voc k = h7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && mk7.g1().getInt("statusgiftpage", 0) < 2) {
                mk7.g1().edit().putInt("statusgiftpage", mk7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) an3Var).currentAccount;
                i3 = ((e) an3Var).currentAccount;
                long e = t9f.h(i3).e();
                uleVar = ((e) an3Var).resourceProvider;
                v4b v4bVar = new v4b(context, i2, e, uleVar, null);
                v4bVar.m2(k, null);
                v4bVar.t2();
                v4bVar.show();
                hba hbaVar = hbaVarArr[0];
                if (hbaVar != null) {
                    an3Var.Q0 = null;
                    hbaVar.dismiss();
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
        an3Var.getMessagesController().A5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            lo loVar = an3Var.J3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            loVar.a(obj);
        }
        hba hbaVar2 = hbaVarArr[0];
        if (hbaVar2 != null) {
            an3Var.Q0 = null;
            hbaVar2.dismiss();
        }
    }
}
