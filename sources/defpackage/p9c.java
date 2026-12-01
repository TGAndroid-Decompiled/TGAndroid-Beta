package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class p9c implements phc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public p9c(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    @Override
    public final void a(Object obj) {
        ?? r0;
        String a0;
        byte b = this.a;
        r55 r55Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                aac aacVar = (aac) obj3;
                z77 z77Var = (z77) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = z77Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                aacVar.getMessagesStorage().Z1(j, z77Var.k);
                kr7.f(aacVar.currentAccount).k(129, z77Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                gl.r((h83) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.r0(r0 == true ? 1 : 0);
                    return;
                }
                return;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((hd) obj2).q(150L);
                yk3 yk3Var = ((vj3) obj3).b;
                Boolean bool = yk3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    yk3Var.getMessagesController().k(this.b, yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I)), null, yk3Var, false, runnable, new sd(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                cy4 cy4Var = (cy4) obj3;
                cy4Var.d(j).c = (ArrayList) obj;
                cy4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                phc phcVar = (phc) obj2;
                r55 r55Var2 = (r55) obj;
                if (j == ((i65) obj3).l()) {
                    r55Var = r55Var2;
                }
                phcVar.a(r55Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((yg7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    zw7.g(j);
                    zw7.s(2131749504, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = ue6.a0(null, null, 2131749496, str, mx7.l(j));
                } else {
                    a0 = ue6.a0(null, null, 2131749573, str);
                }
                mx7.v(tL_starGiftUnique, a0);
                return;
            case 7:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).u2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                tza tzaVar = (tza) obj3;
                fg7 fg7Var = (fg7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < fg7Var.l4.g2.f()) {
                    lh1 G0 = fg7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new r9c(tzaVar, tL_premium_boostsStatus, j2, fg7Var, (byte) 8));
                    return;
                }
                tzaVar.b2.setLoading(false);
                tzaVar.v2(true);
                return;
        }
    }

    public p9c(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
