package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class qbf implements yjf {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public qbf(Object obj, long j, TLObject tLObject, byte b) {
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
        v75 v75Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ecf ecfVar = (ecf) obj3;
                z77 z77Var = (z77) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                fac facVar = z77Var.k;
                facVar.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    facVar.summarizedOpen = false;
                }
                ecfVar.getMessagesStorage().e2(j, z77Var.k);
                ws7.f(ecfVar.currentAccount).k(131, z77Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                pm.r((n73) obj2);
                if (!dataSettingsActivity.Z && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.Z = z;
                dataSettingsActivity.b0 = l.longValue();
                dataSettingsActivity.a0 = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.z0(r0 == true ? 1 : 0);
                    return;
                }
                return;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((bf) obj2).r(150L);
                jl3 jl3Var = ((jk3) obj3).b;
                Boolean bool = jl3Var.K.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    jl3Var.getMessagesController().k(this.b, jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L)), null, jl3Var, false, runnable, new eg(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                ry4 ry4Var = (ry4) obj3;
                ry4Var.d(j).c = (ArrayList) obj;
                ry4Var.f(j, (zqd) obj2);
                return;
            case 4:
                yjf yjfVar = (yjf) obj2;
                v75 v75Var2 = (v75) obj;
                if (j == ((l85) obj3).l()) {
                    v75Var = v75Var2;
                }
                yjfVar.a(v75Var);
                return;
            case 5:
                idc idcVar = (idc) obj2;
                ((ky7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    uy7.g(j);
                    uy7.s(2131749412, idcVar.gift);
                    return;
                }
                return;
            case 6:
                nxc nxcVar = (nxc) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = rf6.a0(null, null, 2131749404, str, mz7.n(j));
                } else {
                    a0 = rf6.a0(null, null, 2131749484, str);
                }
                mz7.x(nxcVar, a0, null);
                return;
            case 7:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).R2((Context) obj2, j, (iub) obj);
                return;
            case 8:
                zxa zxaVar = (zxa) obj3;
                gg7 gg7Var = (gg7) obj2;
                osd osdVar = (osd) obj;
                if (osdVar != null && osdVar.level < gg7Var.r4.p2.f()) {
                    e17 I0 = gg7Var.I0();
                    long j2 = this.b;
                    I0.G(j2, osdVar, new sbf(zxaVar, osdVar, j2, gg7Var, (byte) 8));
                    return;
                }
                zxaVar.e2.setLoading(false);
                zxaVar.F2(true);
                return;
            default:
                qab qabVar = (qab) obj3;
                cof cofVar = (cof) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!qabVar.i && qabVar.q == cofVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    dd8.q(" ms", sb);
                    qabVar.r = arrayList;
                    qabVar.s = true;
                    qabVar.a();
                    qabVar.q();
                    return;
                }
                return;
        }
    }

    public qbf(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
