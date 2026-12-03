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
public final class oac implements qic {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public oac(Object obj, long j, TLObject tLObject, byte b) {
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
        n65 n65Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                zac zacVar = (zac) obj3;
                u87 u87Var = (u87) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = u87Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                zacVar.getMessagesStorage().a2(j, u87Var.k);
                es7.f(zacVar.currentAccount).k(129, u87Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                pl.r((b93) obj2);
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
                ((qd) obj2).q(150L);
                sl3 sl3Var = ((pk3) obj3).b;
                Boolean bool = sl3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    sl3Var.getMessagesController().k(this.b, sl3Var.getMessagesController().X1(Long.valueOf(sl3Var.I)), null, sl3Var, false, runnable, new be(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                yy4 yy4Var = (yy4) obj3;
                yy4Var.d(j).c = (ArrayList) obj;
                yy4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                qic qicVar = (qic) obj2;
                n65 n65Var2 = (n65) obj;
                if (j == ((e75) obj3).l()) {
                    n65Var = n65Var2;
                }
                qicVar.a(n65Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((vh7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    tx7.g(j);
                    tx7.s(2131749504, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = qf6.a0(null, null, 2131749496, str, gy7.m(j));
                } else {
                    a0 = qf6.a0(null, null, 2131749573, str);
                }
                gy7.w(tL_starGiftUnique, a0);
                return;
            case 7:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj3).v2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                q0b q0bVar = (q0b) obj3;
                ah7 ah7Var = (ah7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < ah7Var.n4.h2.f()) {
                    zh1 G0 = ah7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new qac(q0bVar, tL_premium_boostsStatus, j2, ah7Var, (byte) 8));
                    return;
                }
                q0bVar.b2.setLoading(false);
                q0bVar.v2(true);
                return;
        }
    }

    public oac(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
