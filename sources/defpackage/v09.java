package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class v09 extends qba {
    public final hba[] i2;
    public final ProfileActivity j2;

    public v09(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, ule uleVar, int i2, hba[] hbaVarArr) {
        super(profileActivity2, activity, true, num, i, true, uleVar, i2);
        this.j2 = profileActivity;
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
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible;
        Long l2;
        long j;
        boolean z;
        int i;
        int i2;
        int i3;
        hba[] hbaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            voc k = h7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && mk7.g1().getInt("statusgiftpage", 0) < 2) {
                mk7.g1().edit().putInt("statusgiftpage", mk7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                v4b v4bVar = new v4b(context, i2, t9f.h(i3).e(), profileActivity.D0, null);
                v4bVar.m2(k, null);
                v4bVar.t2();
                v4bVar.show();
                hba hbaVar = hbaVarArr[0];
                if (hbaVar != null) {
                    profileActivity.f6 = null;
                    hbaVar.dismiss();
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
        profileActivity.I = l2;
        mk7 messagesController = profileActivity.getMessagesController();
        bxb bxbVar = profileActivity.I2;
        if (bxbVar == null) {
            j = 0;
        } else {
            j = -bxbVar.id;
        }
        messagesController.z5(j, tL_emojiStatus2, tL_starGiftUnique, null);
        an anVar = profileActivity.J;
        if (anVar != null) {
            if (l == null) {
                if (profileActivity.I2 == null) {
                    anVar.g(profileActivity.w2(), true);
                } else {
                    anVar.g(null, true);
                }
            } else {
                anVar.j(l.longValue(), true);
            }
            an anVar2 = profileActivity.J;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            anVar2.m(z, true);
        }
        if (l != null) {
            lo loVar = profileActivity.h0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            loVar.a(obj);
        }
        profileActivity.j4();
        profileActivity.l4();
        hba hbaVar2 = hbaVarArr[0];
        if (hbaVar2 != null) {
            profileActivity.f6 = null;
            hbaVar2.dismiss();
        }
    }
}
