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
public final class nac implements pic {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public nac(Object obj, long j, TLObject tLObject, byte b) {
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
        l65 l65Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                yac yacVar = (yac) obj3;
                s87 s87Var = (s87) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = s87Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                yacVar.getMessagesStorage().Z1(j, s87Var.k);
                ds7.f(yacVar.currentAccount).k(129, s87Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                ol.r((a93) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.s0(r0 == true ? 1 : 0);
                    return;
                }
                return;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((pd) obj2).q(150L);
                rl3 rl3Var = ((ok3) obj3).b;
                Boolean bool = rl3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    rl3Var.getMessagesController().k(this.b, rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I)), null, rl3Var, false, runnable, new ae(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                wy4 wy4Var = (wy4) obj3;
                wy4Var.d(j).c = (ArrayList) obj;
                wy4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                pic picVar = (pic) obj2;
                l65 l65Var2 = (l65) obj;
                if (j == ((c75) obj3).l()) {
                    l65Var = l65Var2;
                }
                picVar.a(l65Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((th7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    sx7.g(j);
                    sx7.s(2131749504, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = of6.a0(null, null, 2131749496, str, fy7.l(j));
                } else {
                    a0 = of6.a0(null, null, 2131749573, str);
                }
                fy7.v(tL_starGiftUnique, a0);
                return;
            case 7:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).v2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                p0b p0bVar = (p0b) obj3;
                yg7 yg7Var = (yg7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < yg7Var.l4.h2.f()) {
                    yh1 G0 = yg7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new pac(p0bVar, tL_premium_boostsStatus, j2, yg7Var, (byte) 8));
                    return;
                }
                p0bVar.b2.setLoading(false);
                p0bVar.v2(true);
                return;
        }
    }

    public nac(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
