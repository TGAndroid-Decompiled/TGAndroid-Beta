package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class un3 extends iia {
    public final zha[] i2;
    public final bp3 j2;

    public un3(bp3 bp3Var, bp3 bp3Var2, Activity activity, Integer num, f6c f6cVar, zha[] zhaVarArr) {
        super(bp3Var2, activity, true, num, 0, f6cVar);
        this.j2 = bp3Var;
        this.i2 = zhaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.j2).currentAccount;
            if (afb.v(i, false).k(tL_starGiftUnique.id) != null && ep7.e1().getInt("statusgiftpage", 0) < 2) {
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
        f6c f6cVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        zha[] zhaVarArr = this.i2;
        bp3 bp3Var = this.j2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) bp3Var).currentAccount;
            TL_stars.SavedStarGift k = afb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ep7.e1().getInt("statusgiftpage", 0) < 2) {
                ep7.e1().edit().putInt("statusgiftpage", ep7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) bp3Var).currentAccount;
                i3 = ((e) bp3Var).currentAccount;
                long e = ztc.h(i3).e();
                f6cVar = ((e) bp3Var).resourceProvider;
                pcb pcbVar = new pcb(context, i2, e, f6cVar, null);
                pcbVar.k2(k, null);
                pcbVar.q2();
                pcbVar.show();
                zha zhaVar = zhaVarArr[0];
                if (zhaVar != null) {
                    bp3Var.Q0 = null;
                    zhaVar.dismiss();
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
        bp3Var.getMessagesController().w5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            zn znVar = bp3Var.J3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            znVar.a(obj);
        }
        zha zhaVar2 = zhaVarArr[0];
        if (zhaVar2 != null) {
            bp3Var.Q0 = null;
            zhaVar2.dismiss();
        }
    }
}
