package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ez8 extends v9a {
    public final m9a[] i2;
    public final ProfileActivity j2;

    public ez8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, wie wieVar, int i2, m9a[] m9aVarArr) {
        super(profileActivity2, activity, true, num, i, true, wieVar, i2);
        this.j2 = profileActivity;
        this.i2 = m9aVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.j2).currentAccount;
            if (o5b.v(i, false).k(tL_starGiftUnique.id) != null && gj7.g1().getInt("statusgiftpage", 0) < 2) {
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
        m9a[] m9aVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            dmc k = o5b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && gj7.g1().getInt("statusgiftpage", 0) < 2) {
                gj7.g1().edit().putInt("statusgiftpage", gj7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                c3b c3bVar = new c3b(context, i2, b6f.h(i3).e(), profileActivity.D0, null);
                c3bVar.m2(k, null);
                c3bVar.t2();
                c3bVar.show();
                m9a m9aVar = m9aVarArr[0];
                if (m9aVar != null) {
                    profileActivity.f6 = null;
                    m9aVar.dismiss();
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
        gj7 messagesController = profileActivity.getMessagesController();
        tub tubVar = profileActivity.I2;
        if (tubVar == null) {
            j = 0;
        } else {
            j = -tubVar.id;
        }
        messagesController.B5(j, tL_emojiStatus2, tL_starGiftUnique, null);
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
        m9a m9aVar2 = m9aVarArr[0];
        if (m9aVar2 != null) {
            profileActivity.f6 = null;
            m9aVar2.dismiss();
        }
    }
}
