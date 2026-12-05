package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class gx8 extends g8a {
    public final w7a[] f2;
    public final ProfileActivity g2;

    public gx8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, hvb hvbVar, int i2, w7a[] w7aVarArr) {
        super(profileActivity2, activity, true, num, i, true, hvbVar, i2);
        this.g2 = profileActivity;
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
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible;
        Long l2;
        long j;
        boolean z;
        int i;
        int i2;
        int i3;
        w7a[] w7aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = o4b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && kh7.e1().getInt("statusgiftpage", 0) < 2) {
                kh7.e1().edit().putInt("statusgiftpage", kh7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                d2b d2bVar = new d2b(context, i2, nic.h(i3).e(), profileActivity.A0, null);
                d2bVar.i2(k, null);
                d2bVar.n2();
                d2bVar.show();
                w7a w7aVar = w7aVarArr[0];
                if (w7aVar != null) {
                    profileActivity.T5 = null;
                    w7aVar.dismiss();
                    return;
                }
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible2 = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible2.collectible_id = tL_starGiftUnique.id;
            tL_inputEmojiStatusCollectible = tL_inputEmojiStatusCollectible2;
            if (num != null) {
                tL_inputEmojiStatusCollectible2.flags |= 1;
                tL_inputEmojiStatusCollectible2.until = num.intValue();
                tL_inputEmojiStatusCollectible = tL_inputEmojiStatusCollectible2;
            }
        } else if (l == null) {
            tL_inputEmojiStatusCollectible = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = l.longValue();
            tL_inputEmojiStatusCollectible = tL_emojiStatus;
            if (num != null) {
                tL_emojiStatus.flags |= 1;
                tL_emojiStatus.until = num.intValue();
                tL_inputEmojiStatusCollectible = tL_emojiStatus;
            }
        }
        if (tL_starGiftUnique != null) {
            l2 = Long.valueOf(tL_starGiftUnique.id);
        } else {
            l2 = null;
        }
        profileActivity.F = l2;
        kh7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.v5(j, tL_inputEmojiStatusCollectible, tL_starGiftUnique);
        cm cmVar = profileActivity.G;
        if (cmVar != null) {
            if (l == null) {
                if (profileActivity.F2 == null) {
                    cmVar.g(profileActivity.i2(), true);
                } else {
                    cmVar.g(null, true);
                }
            } else {
                cmVar.j(l.longValue(), true);
            }
            cm cmVar2 = profileActivity.G;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            cmVar2.m(z, true);
        }
        if (l != null) {
            mn mnVar = profileActivity.e0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            mnVar.a(obj);
        }
        profileActivity.M3();
        profileActivity.O3();
        w7a w7aVar2 = w7aVarArr[0];
        if (w7aVar2 != null) {
            profileActivity.T5 = null;
            w7aVar2.dismiss();
        }
    }
}
