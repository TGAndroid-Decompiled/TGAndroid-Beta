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
public final class uf implements ubf {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Serializable h;

    public uf(int i, long j, ule uleVar, ubf ubfVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.c = i;
        this.d = arrayList;
        this.b = j;
        this.e = activity;
        this.f = uleVar;
        this.g = ubfVar;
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
                ule uleVar = (ule) obj3;
                ubf ubfVar = (ubf) obj2;
                HashMap hashMap = (HashMap) serializable;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = this.c;
                if (booleanValue) {
                    SharedPreferences.Editor edit = mk7.w1(i).d4.edit();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        Long l = (Long) obj6;
                        long longValue = l.longValue();
                        long Q1 = mk7.w1(i).Q1(longValue);
                        if (Q1 <= 0 && longValue > 0) {
                            Q1 = gj3.j(mk7.w1(i).R2(longValue));
                        }
                        edit.putLong(nu8.n(longValue, "ask_paid_message_", "_price"), Q1);
                        h7b.v(i, false).O.put(l, Long.valueOf(System.currentTimeMillis()));
                    }
                    edit.apply();
                }
                ig igVar = new ig(i, this.b, uleVar, ubfVar, activity, arrayList, hashMap);
                if (!h7b.v(i, false).e) {
                    h7b v = h7b.v(i, false);
                    v.e = false;
                    v.n(igVar, false, true);
                    v.e = true;
                    return;
                }
                igVar.run();
                return;
            case 1:
                vh2 vh2Var = (vh2) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) obj3;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj2;
                String str = (String) serializable;
                int intValue = ((Integer) obj).intValue();
                boolean[] zArr = new boolean[1];
                if ((tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                    z = true;
                }
                long j = vh2Var.Q;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = vh2Var.H;
                long j2 = this.b;
                eh2 eh2Var = new eh2(vh2Var, j2, j, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, intValue, zArr, j2);
                eh2Var.b1 = new fh2(vh2Var, intValue, j2, this.c, z, zArr);
                vh2Var.presentFragment(eh2Var);
                return;
            default:
                Boolean bool = (Boolean) obj;
                String str2 = LaunchActivity.I1;
                ?? tLMethod = new TLMethod();
                int i3 = this.c;
                tLMethod.bot = mk7.w1(i3).s1(this.b);
                tLMethod.enabled = true;
                tLMethod.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new av((LaunchActivity) obj5, i3, (an3) obj4, (e) obj3, (k2d) obj2, (String) serializable), 66);
                return;
        }
    }

    public uf(vh2 vh2Var, long j, int i, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.d = vh2Var;
        this.b = j;
        this.c = i;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.g = tL_chatBannedRights;
        this.h = str;
    }

    public uf(LaunchActivity launchActivity, int i, long j, an3 an3Var, e eVar, k2d k2dVar, String str) {
        this.d = launchActivity;
        this.c = i;
        this.b = j;
        this.e = an3Var;
        this.f = eVar;
        this.g = k2dVar;
        this.h = str;
    }
}
