package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class sz8 extends naa {
    public final caa[] f2;
    public final ProfileActivity g2;

    public sz8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, ayb aybVar, int i2, caa[] caaVarArr) {
        super(profileActivity2, activity, true, num, i, true, aybVar, i2);
        this.g2 = profileActivity;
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
        caa[] caaVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = e7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && mj7.e1().getInt("statusgiftpage", 0) < 2) {
                mj7.e1().edit().putInt("statusgiftpage", mj7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                t4b t4bVar = new t4b(context, i2, glc.h(i3).e(), profileActivity.A0, null);
                t4bVar.j2(k, null);
                t4bVar.p2();
                t4bVar.show();
                caa caaVar = caaVarArr[0];
                if (caaVar != null) {
                    profileActivity.k6 = null;
                    caaVar.dismiss();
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
        TLRPC.TL_emojiStatus tL_emojiStatus2 = tL_inputEmojiStatusCollectible;
        if (tL_starGiftUnique != null) {
            l2 = Long.valueOf(tL_starGiftUnique.id);
        } else {
            l2 = null;
        }
        profileActivity.F = l2;
        mj7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.v5(j, tL_emojiStatus2, tL_starGiftUnique, null);
        om omVar = profileActivity.G;
        if (omVar != null) {
            if (l == null) {
                if (profileActivity.F2 == null) {
                    omVar.g(profileActivity.s2(), true);
                } else {
                    omVar.g(null, true);
                }
            } else {
                omVar.j(l.longValue(), true);
            }
            om omVar2 = profileActivity.G;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            omVar2.m(z, true);
        }
        if (l != null) {
            yn ynVar = profileActivity.e0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            ynVar.a(obj);
        }
        profileActivity.X3();
        profileActivity.Z3();
        caa caaVar2 = caaVarArr[0];
        if (caaVar2 != null) {
            profileActivity.k6 = null;
            caaVar2.dismiss();
        }
    }
}
