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
public final class s9c implements shc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public s9c(Object obj, long j, TLObject tLObject, byte b) {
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
        s55 s55Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                dac dacVar = (dac) obj3;
                a87 a87Var = (a87) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = a87Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                dacVar.getMessagesStorage().Z1(j, a87Var.k);
                nr7.f(dacVar.currentAccount).k(129, a87Var, Boolean.TRUE);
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
                dy4 dy4Var = (dy4) obj3;
                dy4Var.d(j).c = (ArrayList) obj;
                dy4Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                shc shcVar = (shc) obj2;
                s55 s55Var2 = (s55) obj;
                if (j == ((j65) obj3).l()) {
                    s55Var = s55Var2;
                }
                shcVar.a(s55Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((zg7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    cx7.g(j);
                    cx7.s(2131749504, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = ve6.a0(null, null, 2131749496, str, px7.l(j));
                } else {
                    a0 = ve6.a0(null, null, 2131749573, str);
                }
                px7.v(tL_starGiftUnique, a0);
                return;
            case 7:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj3).u2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            default:
                wza wzaVar = (wza) obj3;
                fg7 fg7Var = (fg7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < fg7Var.l4.g2.f()) {
                    lh1 G0 = fg7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new u9c(wzaVar, tL_premium_boostsStatus, j2, fg7Var, (byte) 8));
                    return;
                }
                wzaVar.b2.setLoading(false);
                wzaVar.v2(true);
                return;
        }
    }

    public s9c(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
