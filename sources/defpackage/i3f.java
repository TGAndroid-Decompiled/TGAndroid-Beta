package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class i3f implements ubf {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public i3f(Object obj, long j, TLObject tLObject, byte b) {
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
        pa5 pa5Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                x3f x3fVar = (x3f) obj3;
                dc7 dc7Var = (dc7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = dc7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                x3fVar.getMessagesStorage().e2(j, dc7Var.k);
                ex7.f(x3fVar.currentAccount).k(131, dc7Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                nm.r((c93) obj2);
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
                ((ze) obj2).r(150L);
                an3 an3Var = ((zl3) obj3).b;
                Boolean bool = an3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    an3Var.getMessagesController().k(this.b, an3Var.getMessagesController().b2(Long.valueOf(an3Var.L)), null, an3Var, false, runnable, new cg(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                h15 h15Var = (h15) obj3;
                h15Var.d(j).c = (ArrayList) obj;
                h15Var.f(j, (hid) obj2);
                return;
            case 4:
                ubf ubfVar = (ubf) obj2;
                pa5 pa5Var2 = (pa5) obj;
                if (j == ((fb5) obj3).l()) {
                    pa5Var = pa5Var2;
                }
                ubfVar.a(pa5Var);
                return;
            case 5:
                vgc vgcVar = (vgc) obj2;
                ((s28) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    d38.g(j);
                    d38.s(2131749412, vgcVar.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = fj6.a0(null, null, 2131749404, str, v38.n(j));
                } else {
                    a0 = fj6.a0(null, null, 2131749484, str);
                }
                v38.x(tL_starGiftUnique, a0, null);
                return;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (yzb) obj);
                return;
            case 8:
                v4b v4bVar = (v4b) obj3;
                mk7 mk7Var = (mk7) obj2;
                ujd ujdVar = (ujd) obj;
                if (ujdVar != null && ujdVar.level < mk7Var.r4.p2.f()) {
                    li1 I0 = mk7Var.I0();
                    long j2 = this.b;
                    I0.b(j2, ujdVar, new k3f(v4bVar, ujdVar, j2, mk7Var, (byte) 8));
                    return;
                }
                v4bVar.e2.setLoading(false);
                v4bVar.E2(true);
                return;
            default:
                uhb uhbVar = (uhb) obj3;
                agf agfVar = (agf) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!uhbVar.i && uhbVar.q == agfVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    y69.r(" ms", sb);
                    uhbVar.r = arrayList;
                    uhbVar.s = true;
                    uhbVar.a();
                    uhbVar.q();
                    return;
                }
                return;
        }
    }

    public i3f(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
