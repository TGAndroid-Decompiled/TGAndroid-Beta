package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class n69 extends iia {
    public final zha[] i2;
    public final ProfileActivity j2;

    public n69(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, f6c f6cVar, int i2, zha[] zhaVarArr) {
        super(profileActivity2, activity, true, num, i, true, f6cVar, i2);
        this.j2 = profileActivity;
        this.i2 = zhaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.j2).currentAccount;
            if (afb.v(i, false).k(tL_starGiftUnique.id) != null && ep7.e1().getInt("statusgiftpage", 0) < 2) {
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
        zha[] zhaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = afb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ep7.e1().getInt("statusgiftpage", 0) < 2) {
                ep7.e1().edit().putInt("statusgiftpage", ep7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                pcb pcbVar = new pcb(context, i2, ztc.h(i3).e(), profileActivity.D0, null);
                pcbVar.k2(k, null);
                pcbVar.q2();
                pcbVar.show();
                zha zhaVar = zhaVarArr[0];
                if (zhaVar != null) {
                    profileActivity.n6 = null;
                    zhaVar.dismiss();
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
        ep7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.I2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.v5(j, tL_emojiStatus2, tL_starGiftUnique, null);
        pm pmVar = profileActivity.J;
        if (pmVar != null) {
            if (l == null) {
                if (profileActivity.I2 == null) {
                    pmVar.g(profileActivity.z2(), true);
                } else {
                    pmVar.g(null, true);
                }
            } else {
                pmVar.j(l.longValue(), true);
            }
            pm pmVar2 = profileActivity.J;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            pmVar2.m(z, true);
        }
        if (l != null) {
            zn znVar = profileActivity.h0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            znVar.a(obj);
        }
        profileActivity.e4();
        profileActivity.g4();
        zha zhaVar2 = zhaVarArr[0];
        if (zhaVar2 != null) {
            profileActivity.n6 = null;
            zhaVar2.dismiss();
        }
    }
}
