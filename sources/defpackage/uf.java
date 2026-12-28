package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uf implements d8f {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Serializable h;

    public uf(int i, long j, wie wieVar, d8f d8fVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.c = i;
        this.d = arrayList;
        this.b = j;
        this.e = activity;
        this.f = wieVar;
        this.g = d8fVar;
        this.h = hashMap;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Serializable serializable = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj5;
                Activity activity = (Activity) obj4;
                wie wieVar = (wie) obj3;
                d8f d8fVar = (d8f) obj2;
                HashMap hashMap = (HashMap) serializable;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = this.c;
                if (booleanValue) {
                    SharedPreferences.Editor edit = gj7.w1(i).d4.edit();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        Long l = (Long) obj6;
                        long longValue = l.longValue();
                        long Q1 = gj7.w1(i).Q1(longValue);
                        if (Q1 <= 0 && longValue > 0) {
                            Q1 = fj3.j(gj7.w1(i).T2(longValue));
                        }
                        edit.putLong(vs8.n(longValue, "ask_paid_message_", "_price"), Q1);
                        o5b.v(i, false).O.put(l, Long.valueOf(System.currentTimeMillis()));
                    }
                    edit.apply();
                }
                ig igVar = new ig(i, this.b, wieVar, d8fVar, activity, arrayList, hashMap);
                if (!o5b.v(i, false).e) {
                    o5b v = o5b.v(i, false);
                    v.e = false;
                    v.n(igVar, false, true);
                    v.e = true;
                    return;
                }
                igVar.run();
                return;
            case 1:
                uh2 uh2Var = (uh2) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) obj3;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj2;
                String str = (String) serializable;
                int intValue = ((Integer) obj).intValue();
                boolean[] zArr = new boolean[1];
                if ((tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                    z = true;
                }
                long j = uh2Var.Q;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = uh2Var.H;
                long j2 = this.b;
                dh2 dh2Var = new dh2(uh2Var, j2, j, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, intValue, zArr, j2);
                dh2Var.b1 = new eh2(uh2Var, intValue, j2, this.c, z, zArr);
                uh2Var.presentFragment(dh2Var);
                return;
            default:
                Boolean bool = (Boolean) obj;
                String str2 = LaunchActivity.I1;
                ?? tLMethod = new TLMethod();
                int i3 = this.c;
                tLMethod.bot = gj7.w1(i3).s1(this.b);
                tLMethod.enabled = true;
                tLMethod.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new av((LaunchActivity) obj5, i3, (zm3) obj4, (e) obj3, (qzc) obj2, (String) serializable), 66);
                return;
        }
    }

    public uf(uh2 uh2Var, long j, int i, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.d = uh2Var;
        this.b = j;
        this.c = i;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.g = tL_chatBannedRights;
        this.h = str;
    }

    public uf(LaunchActivity launchActivity, int i, long j, zm3 zm3Var, e eVar, qzc qzcVar, String str) {
        this.d = launchActivity;
        this.c = i;
        this.b = j;
        this.e = zm3Var;
        this.f = eVar;
        this.g = qzcVar;
        this.h = str;
    }
}
