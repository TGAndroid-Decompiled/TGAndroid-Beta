package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class rz8 extends maa {
    public final baa[] f2;
    public final ProfileActivity g2;

    public rz8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, yxb yxbVar, int i2, baa[] baaVarArr) {
        super(profileActivity2, activity, true, num, i, true, yxbVar, i2);
        this.g2 = profileActivity;
        this.f2 = baaVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (d7b.v(i, false).k(tL_starGiftUnique.id) != null && lj7.e1().getInt("statusgiftpage", 0) < 2) {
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
        baa[] baaVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = d7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && lj7.e1().getInt("statusgiftpage", 0) < 2) {
                lj7.e1().edit().putInt("statusgiftpage", lj7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                s4b s4bVar = new s4b(context, i2, dlc.h(i3).e(), profileActivity.A0, null);
                s4bVar.j2(k, null);
                s4bVar.p2();
                s4bVar.show();
                baa baaVar = baaVarArr[0];
                if (baaVar != null) {
                    profileActivity.k6 = null;
                    baaVar.dismiss();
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
        lj7 messagesController = profileActivity.getMessagesController();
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
        baa baaVar2 = baaVarArr[0];
        if (baaVar2 != null) {
            profileActivity.k6 = null;
            baaVar2.dismiss();
        }
    }
}
