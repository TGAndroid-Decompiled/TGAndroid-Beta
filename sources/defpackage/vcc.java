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
public final class vcc implements xkc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public vcc(Object obj, long j, TLObject tLObject, byte b) {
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
        g85 g85Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hdc hdcVar = (hdc) obj3;
                ca7 ca7Var = (ca7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = ca7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                hdcVar.getMessagesStorage().a2(j, ca7Var.k);
                ru7.f(hdcVar.currentAccount).k(131, ca7Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                am.r((i93) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.t0(r0 == true ? 1 : 0);
                    return;
                }
                return;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((ce) obj2).r(150L);
                am3 am3Var = ((xk3) obj3).b;
                Boolean bool = am3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    am3Var.getMessagesController().k(this.b, am3Var.getMessagesController().X1(Long.valueOf(am3Var.I)), null, am3Var, false, runnable, new ne(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                oz4 oz4Var = (oz4) obj3;
                oz4Var.d(j).c = (ArrayList) obj;
                oz4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                xkc xkcVar = (xkc) obj2;
                g85 g85Var2 = (g85) obj;
                if (j == ((w85) obj3).l()) {
                    g85Var = g85Var2;
                }
                xkcVar.a(g85Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((fi7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    b08.g(j);
                    b08.s(2131749488, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = jh6.a0(null, null, 2131749480, str, q08.n(j));
                } else {
                    a0 = jh6.a0(null, null, 2131749560, str);
                }
                q08.x(tL_starGiftUnique, a0);
                return;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).G2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                d3b d3bVar = (d3b) obj3;
                li7 li7Var = (li7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < li7Var.n4.h2.f()) {
                    gi1 G0 = li7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new xcc(d3bVar, tL_premium_boostsStatus, j2, li7Var, (byte) 8));
                    return;
                }
                d3bVar.b2.setLoading(false);
                d3bVar.y2(true);
                return;
        }
    }

    public vcc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
