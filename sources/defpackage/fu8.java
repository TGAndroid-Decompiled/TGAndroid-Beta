package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class fu8 extends f5a {
    public final v4a[] f2;
    public final ProfileActivity g2;

    public fu8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, trb trbVar, int i2, v4a[] v4aVarArr) {
        super(profileActivity2, activity, true, num, i, true, trbVar, i2);
        this.g2 = profileActivity;
        this.f2 = v4aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (e1b.v(i, false).k(tL_starGiftUnique.id) != null && ef7.e1().getInt("statusgiftpage", 0) < 2) {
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
        v4a[] v4aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = e1b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ef7.e1().getInt("statusgiftpage", 0) < 2) {
                ef7.e1().edit().putInt("statusgiftpage", ef7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                sya syaVar = new sya(context, i2, wec.h(i3).e(), profileActivity.A0, null);
                syaVar.o2(k, null);
                syaVar.t2();
                syaVar.show();
                v4a v4aVar = v4aVarArr[0];
                if (v4aVar != null) {
                    profileActivity.T5 = null;
                    v4aVar.dismiss();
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
        ef7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.u5(j, tL_inputEmojiStatusCollectible, tL_starGiftUnique);
        ul ulVar = profileActivity.G;
        if (ulVar != null) {
            if (l == null) {
                if (profileActivity.F2 == null) {
                    ulVar.g(profileActivity.h2(), true);
                } else {
                    ulVar.g(null, true);
                }
            } else {
                ulVar.j(l.longValue(), true);
            }
            ul ulVar2 = profileActivity.G;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            ulVar2.m(z, true);
        }
        if (l != null) {
            zm zmVar = profileActivity.e0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            zmVar.a(obj);
        }
        profileActivity.L3();
        profileActivity.N3();
        v4a v4aVar2 = v4aVarArr[0];
        if (v4aVar2 != null) {
            profileActivity.T5 = null;
            v4aVar2.dismiss();
        }
    }
}
