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
public final class pnc implements yvc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public pnc(Object obj, long j, TLObject tLObject, byte b) {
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
        pd5 pd5Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                boc bocVar = (boc) obj3;
                ug7 ug7Var = (ug7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = ug7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                bocVar.getMessagesStorage().c2(j, ug7Var.k);
                v18.f(bocVar.currentAccount).k(131, ug7Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                cm.r((cb3) obj2);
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
                ((ee) obj2).r(150L);
                bp3 bp3Var = ((yn3) obj3).b;
                Boolean bool = bp3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    bp3Var.getMessagesController().k(this.b, bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L)), null, bp3Var, false, runnable, new pe(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                i45 i45Var = (i45) obj3;
                i45Var.d(j).c = (ArrayList) obj;
                i45Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                yvc yvcVar = (yvc) obj2;
                pd5 pd5Var2 = (pd5) obj;
                if (j == ((ge5) obj3).l()) {
                    pd5Var = pd5Var2;
                }
                yvcVar.a(pd5Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((ln7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    r78.g(j);
                    r78.s(2131749455, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = on6.a0(null, null, 2131749447, str, j88.n(j));
                } else {
                    a0 = on6.a0(null, null, 2131749527, str);
                }
                j88.x(tL_starGiftUnique, a0, null);
                return;
            case 7:
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj3).N2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            case 8:
                pcb pcbVar = (pcb) obj3;
                ep7 ep7Var = (ep7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < ep7Var.q4.h2.f()) {
                    dj1 G0 = ep7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new rnc(pcbVar, tL_premium_boostsStatus, j2, ep7Var, (byte) 8));
                    return;
                }
                pcbVar.e2.setLoading(false);
                pcbVar.A2(true);
                return;
            default:
                ppb ppbVar = (ppb) obj3;
                c0d c0dVar = (c0d) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!ppbVar.h && ppbVar.p == c0dVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    le9.s(" ms", sb);
                    ppbVar.q = arrayList;
                    ppbVar.r = true;
                    ppbVar.a();
                    ppbVar.m();
                    return;
                }
                return;
        }
    }

    public pnc(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
