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
public final class moc implements cxc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public moc(Object obj, long j, TLObject tLObject, byte b) {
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
        ue5 ue5Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                yoc yocVar = (yoc) obj3;
                qh7 qh7Var = (qh7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = qh7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                yocVar.getMessagesStorage().c2(j, qh7Var.k);
                v28.f(yocVar.currentAccount).k(131, qh7Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                cn.r((ec3) obj2);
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
                eq3 eq3Var = ((bp3) obj3).b;
                Boolean bool = eq3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    eq3Var.getMessagesController().k(this.b, eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.L)), null, eq3Var, false, runnable, new qf(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                k55 k55Var = (k55) obj3;
                k55Var.d(j).c = (ArrayList) obj;
                k55Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                cxc cxcVar = (cxc) obj2;
                ue5 ue5Var2 = (ue5) obj;
                if (j == ((lf5) obj3).l()) {
                    ue5Var = ue5Var2;
                }
                cxcVar.a(ue5Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((gn7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    j88.g(j);
                    j88.s(2131749412, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = uo6.a0(null, null, 2131749404, str, b98.n(j));
                } else {
                    a0 = uo6.a0(null, null, 2131749484, str);
                }
                b98.x(tL_starGiftUnique, a0, null);
                return;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            case 8:
                ndb ndbVar = (ndb) obj3;
                cq7 cq7Var = (cq7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < cq7Var.r4.m2.f()) {
                    zj1 I0 = cq7Var.I0();
                    long j2 = this.b;
                    I0.b(j2, tL_premium_boostsStatus, new ooc(ndbVar, tL_premium_boostsStatus, j2, cq7Var, (byte) 8));
                    return;
                }
                ndbVar.e2.setLoading(false);
                ndbVar.E2(true);
                return;
            default:
                rqb rqbVar = (rqb) obj3;
                b1d b1dVar = (b1d) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!rqbVar.i && rqbVar.q == b1dVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    hd9.r(" ms", sb);
                    rqbVar.r = arrayList;
                    rqbVar.s = true;
                    rqbVar.a();
                    rqbVar.o();
                    return;
                }
                return;
        }
    }

    public moc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
