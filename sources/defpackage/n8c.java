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
public final class n8c implements ngc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public n8c(Object obj, long j, TLObject tLObject, byte b) {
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
        u45 u45Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                y8c y8cVar = (y8c) obj3;
                a77 a77Var = (a77) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = a77Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                y8cVar.getMessagesStorage().Z1(j, a77Var.k);
                lq7.f(y8cVar.currentAccount).k(129, a77Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                hl.r((n73) obj2);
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
                ((id) obj2).q(150L);
                gk3 gk3Var = ((cj3) obj3).b;
                Boolean bool = gk3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    gk3Var.getMessagesController().k(this.b, gk3Var.getMessagesController().X1(Long.valueOf(gk3Var.I)), null, gk3Var, false, runnable, new td(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                gx4 gx4Var = (gx4) obj3;
                gx4Var.d(j).c = (ArrayList) obj;
                gx4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                ngc ngcVar = (ngc) obj2;
                u45 u45Var2 = (u45) obj;
                if (j == ((l55) obj3).l()) {
                    u45Var = u45Var2;
                }
                ngcVar.a(u45Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((qf7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    yv7.g(j);
                    yv7.s(2131749504, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = xd6.a0(null, null, 2131749496, str, lw7.l(j));
                } else {
                    a0 = xd6.a0(null, null, 2131749573, str);
                }
                lw7.v(tL_starGiftUnique, a0);
                return;
            case 7:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).u2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                sya syaVar = (sya) obj3;
                ef7 ef7Var = (ef7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < ef7Var.l4.g2.f()) {
                    zg1 G0 = ef7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new p8c(syaVar, tL_premium_boostsStatus, j2, ef7Var, (byte) 8));
                    return;
                }
                syaVar.f2.setLoading(false);
                syaVar.B2(true);
                return;
        }
    }

    public n8c(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
