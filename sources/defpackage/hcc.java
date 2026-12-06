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
public final class hcc implements mkc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public hcc(Object obj, long j, TLObject tLObject, byte b) {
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
        b75 b75Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                tcc tccVar = (tcc) obj3;
                k97 k97Var = (k97) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = k97Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                tccVar.getMessagesStorage().a2(j, k97Var.k);
                yt7.f(tccVar.currentAccount).k(131, k97Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                ul.r((f93) obj2);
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
                ((wd) obj2).t(150L);
                xl3 xl3Var = ((uk3) obj3).b;
                Boolean bool = xl3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    xl3Var.getMessagesController().k(this.b, xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I)), null, xl3Var, false, runnable, new he(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                mz4 mz4Var = (mz4) obj3;
                mz4Var.d(j).c = (ArrayList) obj;
                mz4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                mkc mkcVar = (mkc) obj2;
                b75 b75Var2 = (b75) obj;
                if (j == ((s75) obj3).l()) {
                    b75Var = b75Var2;
                }
                mkcVar.a(b75Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((ci7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    jz7.g(j);
                    jz7.s(2131749505, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = fg6.a0(null, null, 2131749497, str, wz7.m(j));
                } else {
                    a0 = fg6.a0(null, null, 2131749574, str);
                }
                wz7.w(tL_starGiftUnique, a0);
                return;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).F2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                m2b m2bVar = (m2b) obj3;
                qh7 qh7Var = (qh7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < qh7Var.n4.i2.f()) {
                    ei1 G0 = qh7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new jcc(m2bVar, tL_premium_boostsStatus, j2, qh7Var, (byte) 8));
                    return;
                }
                m2bVar.b2.setLoading(false);
                m2bVar.v2(true);
                return;
        }
    }

    public hcc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
