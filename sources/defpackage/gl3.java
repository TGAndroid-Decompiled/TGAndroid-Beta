package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class gl3 extends jca {
    public final zba[] f2;
    public final om3 g2;

    public gl3(om3 om3Var, om3 om3Var2, Activity activity, Integer num, k0c k0cVar, zba[] zbaVarArr) {
        super(om3Var2, activity, true, num, 0, k0cVar);
        this.g2 = om3Var;
        this.f2 = zbaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (a9b.v(i, false).k(tL_starGiftUnique.id) != null && pk7.e1().getInt("statusgiftpage", 0) < 2) {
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
        k0c k0cVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        zba[] zbaVarArr = this.f2;
        om3 om3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) om3Var).currentAccount;
            TL_stars.SavedStarGift k = a9b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && pk7.e1().getInt("statusgiftpage", 0) < 2) {
                pk7.e1().edit().putInt("statusgiftpage", pk7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) om3Var).currentAccount;
                i3 = ((e) om3Var).currentAccount;
                long e = znc.h(i3).e();
                k0cVar = ((e) om3Var).resourceProvider;
                o6b o6bVar = new o6b(context, i2, e, k0cVar, null);
                o6bVar.n2(k, null);
                o6bVar.t2();
                o6bVar.show();
                zba zbaVar = zbaVarArr[0];
                if (zbaVar != null) {
                    om3Var.N0 = null;
                    zbaVar.dismiss();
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
        om3Var.getMessagesController().y5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            yn ynVar = om3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            ynVar.a(obj);
        }
        zba zbaVar2 = zbaVarArr[0];
        if (zbaVar2 != null) {
            om3Var.N0 = null;
            zbaVar2.dismiss();
        }
    }
}
