package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class vpc implements kyc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public vpc(Object obj, long j, TLObject tLObject, byte b) {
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
        ye5 ye5Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hqc hqcVar = (hqc) obj3;
                fi7 fi7Var = (fi7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = fi7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                hqcVar.getMessagesStorage().c2(j, fi7Var.k);
                j38.f(hqcVar.currentAccount).k(131, fi7Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                cn.r((gc3) obj2);
                if (!dataSettingsActivity.Z && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.Z = z;
                dataSettingsActivity.b0 = l.longValue();
                dataSettingsActivity.a0 = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r0 == true ? 1 : 0);
                    return;
                }
                return;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((ef) obj2).r(150L);
                gq3 gq3Var = ((dp3) obj3).b;
                Boolean bool = gq3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    gq3Var.getMessagesController().k(this.b, gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.L)), null, gq3Var, false, runnable, new qf(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                m55 m55Var = (m55) obj3;
                m55Var.d(j).c = (ArrayList) obj;
                m55Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                kyc kycVar = (kyc) obj2;
                ye5 ye5Var2 = (ye5) obj;
                if (j == ((pf5) obj3).l()) {
                    ye5Var = ye5Var2;
                }
                kycVar.a(ye5Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((vn7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    g98.g(j);
                    g98.s(2131749409, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = xo6.a0(null, null, 2131749401, str, z98.n(j));
                } else {
                    a0 = xo6.a0(null, null, 2131749481, str);
                }
                z98.x(tL_starGiftUnique, a0, null);
                return;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            case 8:
                meb mebVar = (meb) obj3;
                pq7 pq7Var = (pq7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < pq7Var.r4.m2.f()) {
                    bk1 H0 = pq7Var.H0();
                    long j2 = this.b;
                    H0.b(j2, tL_premium_boostsStatus, new xpc(mebVar, tL_premium_boostsStatus, j2, pq7Var, (byte) 8));
                    return;
                }
                mebVar.e2.setLoading(false);
                mebVar.E2(true);
                return;
            default:
                qrb qrbVar = (qrb) obj3;
                n2d n2dVar = (n2d) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!qrbVar.i && qrbVar.q == n2dVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    dg9.s(" ms", sb);
                    qrbVar.r = arrayList;
                    qrbVar.s = true;
                    qrbVar.a();
                    qrbVar.o();
                    return;
                }
                return;
        }
    }

    public vpc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
