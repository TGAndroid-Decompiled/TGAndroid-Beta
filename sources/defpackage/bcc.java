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
public final class bcc implements fkc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public bcc(Object obj, long j, TLObject tLObject, byte b) {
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
        v65 v65Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ncc nccVar = (ncc) obj3;
                e97 e97Var = (e97) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = e97Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                nccVar.getMessagesStorage().a2(j, e97Var.k);
                rt7.f(nccVar.currentAccount).k(131, e97Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                pl.r((a93) obj2);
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
                rl3 rl3Var = ((ok3) obj3).b;
                Boolean bool = rl3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    rl3Var.getMessagesController().k(this.b, rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I)), null, rl3Var, false, runnable, new be(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                gz4 gz4Var = (gz4) obj3;
                gz4Var.d(j).c = (ArrayList) obj;
                gz4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                fkc fkcVar = (fkc) obj2;
                v65 v65Var2 = (v65) obj;
                if (j == ((m75) obj3).l()) {
                    v65Var = v65Var2;
                }
                fkcVar.a(v65Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((wh7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    cz7.g(j);
                    cz7.s(2131749504, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = ag6.a0(null, null, 2131749496, str, pz7.m(j));
                } else {
                    a0 = ag6.a0(null, null, 2131749573, str);
                }
                pz7.w(tL_starGiftUnique, a0);
                return;
            case 7:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj3).v2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                d2b d2bVar = (d2b) obj3;
                kh7 kh7Var = (kh7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < kh7Var.n4.i2.f()) {
                    yh1 G0 = kh7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new dcc(d2bVar, tL_premium_boostsStatus, j2, kh7Var, (byte) 8));
                    return;
                }
                d2bVar.b2.setLoading(false);
                d2bVar.v2(true);
                return;
        }
    }

    public bcc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
