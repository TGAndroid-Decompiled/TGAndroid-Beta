package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class v79 extends pja {
    public final gja[] i2;
    public final ProfileActivity j2;

    public v79(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, krd krdVar, int i2, gja[] gjaVarArr) {
        super(profileActivity2, activity, true, num, i, true, krdVar, i2);
        this.j2 = profileActivity;
        this.i2 = gjaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.j2).currentAccount;
            if (sgb.v(i, false).k(tL_starGiftUnique.id) != null && kq7.g1().getInt("statusgiftpage", 0) < 2) {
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
        gja[] gjaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = sgb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && kq7.g1().getInt("statusgiftpage", 0) < 2) {
                kq7.g1().edit().putInt("statusgiftpage", kq7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                geb gebVar = new geb(context, i2, mfe.h(i3).e(), profileActivity.D0, null);
                gebVar.n2(k, null);
                gebVar.t2();
                gebVar.show();
                gja gjaVar = gjaVarArr[0];
                if (gjaVar != null) {
                    profileActivity.f6 = null;
                    gjaVar.dismiss();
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
        kq7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.I2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.B5(j, tL_emojiStatus2, tL_starGiftUnique, null);
        nn nnVar = profileActivity.J;
        if (nnVar != null) {
            if (l == null) {
                if (profileActivity.I2 == null) {
                    nnVar.g(profileActivity.w2(), true);
                } else {
                    nnVar.g(null, true);
                }
            } else {
                nnVar.j(l.longValue(), true);
            }
            nn nnVar2 = profileActivity.J;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            nnVar2.m(z, true);
        }
        if (l != null) {
            yo yoVar = profileActivity.h0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            yoVar.a(obj);
        }
        profileActivity.j4();
        profileActivity.l4();
        gja gjaVar2 = gjaVarArr[0];
        if (gjaVar2 != null) {
            profileActivity.f6 = null;
            gjaVar2.dismiss();
        }
    }
}
