package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ft8 extends g4a {
    public final w3a[] f2;
    public final ProfileActivity g2;

    public ft8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, wqb wqbVar, int i2, w3a[] w3aVarArr) {
        super(profileActivity2, activity, true, num, i, true, wqbVar, i2);
        this.g2 = profileActivity;
        this.f2 = w3aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (e0b.v(i, false).k(tL_starGiftUnique.id) != null && ye7.f1().getInt("statusgiftpage", 0) < 2) {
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
        w3a[] w3aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = e0b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ye7.f1().getInt("statusgiftpage", 0) < 2) {
                ye7.f1().edit().putInt("statusgiftpage", ye7.f1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                sxa sxaVar = new sxa(context, i2, aec.h(i3).e(), profileActivity.A0, null);
                sxaVar.o2(k, null);
                sxaVar.t2();
                sxaVar.show();
                w3a w3aVar = w3aVarArr[0];
                if (w3aVar != null) {
                    profileActivity.Y5 = null;
                    w3aVar.dismiss();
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
        ye7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.v5(j, tL_inputEmojiStatusCollectible, tL_starGiftUnique);
        um umVar = profileActivity.G;
        if (umVar != null) {
            if (l == null) {
                if (profileActivity.F2 == null) {
                    umVar.g(profileActivity.j2(), true);
                } else {
                    umVar.g(null, true);
                }
            } else {
                umVar.j(l.longValue(), true);
            }
            um umVar2 = profileActivity.G;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            umVar2.m(z, true);
        }
        if (l != null) {
            zn znVar = profileActivity.e0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            znVar.a(obj);
        }
        profileActivity.P3();
        profileActivity.R3();
        w3a w3aVar2 = w3aVarArr[0];
        if (w3aVar2 != null) {
            profileActivity.Y5 = null;
            w3aVar2.dismiss();
        }
    }
}
