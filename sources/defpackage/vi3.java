package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class vi3 extends y3a {
    public final o3a[] f2;
    public final dk3 g2;

    public vi3(dk3 dk3Var, dk3 dk3Var2, Activity activity, Integer num, kqb kqbVar, o3a[] o3aVarArr) {
        super(dk3Var2, activity, true, num, 0, kqbVar);
        this.g2 = dk3Var;
        this.f2 = o3aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (wza.v(i, false).k(tL_starGiftUnique.id) != null && ce7.e1().getInt("statusgiftpage", 0) < 2) {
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
        kqb kqbVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        o3a[] o3aVarArr = this.f2;
        dk3 dk3Var = this.g2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) dk3Var).currentAccount;
            TL_stars.SavedStarGift k = wza.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ce7.e1().getInt("statusgiftpage", 0) < 2) {
                ce7.e1().edit().putInt("statusgiftpage", ce7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) dk3Var).currentAccount;
                i3 = ((e) dk3Var).currentAccount;
                long e = pdc.h(i3).e();
                kqbVar = ((e) dk3Var).resourceProvider;
                kxa kxaVar = new kxa(context, i2, e, kqbVar, null);
                kxaVar.o2(k, null);
                kxaVar.t2();
                kxaVar.show();
                o3a o3aVar = o3aVarArr[0];
                if (o3aVar != null) {
                    dk3Var.N0 = null;
                    o3aVar.dismiss();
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
        dk3Var.getMessagesController().v5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            ym ymVar = dk3Var.G3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            ymVar.a(obj);
        }
        o3a o3aVar2 = o3aVarArr[0];
        if (o3aVar2 != null) {
            dk3Var.N0 = null;
            o3aVar2.dismiss();
        }
    }
}
