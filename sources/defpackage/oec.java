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
public final class oec implements qmc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public oec(Object obj, long j, TLObject tLObject, byte b) {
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
        w85 w85Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                afc afcVar = (afc) obj3;
                xa7 xa7Var = (xa7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = xa7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                afcVar.getMessagesStorage().b2(j, xa7Var.k);
                ov7.f(afcVar.currentAccount).k(131, xa7Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                bm.r((w93) obj2);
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
                ((de) obj2).r(150L);
                nm3 nm3Var = ((kl3) obj3).b;
                Boolean bool = nm3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    nm3Var.getMessagesController().k(this.b, nm3Var.getMessagesController().X1(Long.valueOf(nm3Var.I)), null, nm3Var, false, runnable, new oe(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                c05 c05Var = (c05) obj3;
                c05Var.d(j).c = (ArrayList) obj;
                c05Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                qmc qmcVar = (qmc) obj2;
                w85 w85Var2 = (w85) obj;
                if (j == ((n95) obj3).l()) {
                    w85Var = w85Var2;
                }
                qmcVar.a(w85Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((cj7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    a18.g(j);
                    a18.s(2131749479, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = fi6.a0(null, null, 2131749471, str, s18.n(j));
                } else {
                    a0 = fi6.a0(null, null, 2131749551, str);
                }
                s18.x(tL_starGiftUnique, a0, null);
                return;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).G2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                p4b p4bVar = (p4b) obj3;
                ij7 ij7Var = (ij7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < ij7Var.n4.g2.f()) {
                    ji1 G0 = ij7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new qec(p4bVar, tL_premium_boostsStatus, j2, ij7Var, (byte) 8));
                    return;
                }
                p4bVar.b2.setLoading(false);
                p4bVar.x2(true);
                return;
        }
    }

    public oec(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
