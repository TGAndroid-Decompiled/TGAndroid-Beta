package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class b79 extends xia {
    public final oia[] i2;
    public final ProfileActivity j2;

    public b79(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, z6c z6cVar, int i2, oia[] oiaVarArr) {
        super(profileActivity2, activity, true, num, i, true, z6cVar, i2);
        this.j2 = profileActivity;
        this.i2 = oiaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.j2).currentAccount;
            if (zfb.v(i, false).k(tL_starGiftUnique.id) != null && cq7.g1().getInt("statusgiftpage", 0) < 2) {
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
        oia[] oiaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = zfb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && cq7.g1().getInt("statusgiftpage", 0) < 2) {
                cq7.g1().edit().putInt("statusgiftpage", cq7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                ndb ndbVar = new ndb(context, i2, yuc.h(i3).e(), profileActivity.D0, null);
                ndbVar.n2(k, null);
                ndbVar.t2();
                ndbVar.show();
                oia oiaVar = oiaVarArr[0];
                if (oiaVar != null) {
                    profileActivity.f6 = null;
                    oiaVar.dismiss();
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
        cq7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.I2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.A5(j, tL_emojiStatus2, tL_starGiftUnique, null);
        pn pnVar = profileActivity.J;
        if (pnVar != null) {
            if (l == null) {
                if (profileActivity.I2 == null) {
                    pnVar.g(profileActivity.w2(), true);
                } else {
                    pnVar.g(null, true);
                }
            } else {
                pnVar.j(l.longValue(), true);
            }
            pn pnVar2 = profileActivity.J;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            pnVar2.m(z, true);
        }
        if (l != null) {
            ap apVar = profileActivity.h0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            apVar.a(obj);
        }
        profileActivity.j4();
        profileActivity.l4();
        oia oiaVar2 = oiaVarArr[0];
        if (oiaVar2 != null) {
            profileActivity.f6 = null;
            oiaVar2.dismiss();
        }
    }
}
