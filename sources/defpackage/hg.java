package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hg implements kyc {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Serializable h;

    public hg(int i, long j, h8c h8cVar, kyc kycVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.c = i;
        this.d = arrayList;
        this.b = j;
        this.e = activity;
        this.f = h8cVar;
        this.g = kycVar;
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
                h8c h8cVar = (h8c) obj3;
                kyc kycVar = (kyc) obj2;
                HashMap hashMap = (HashMap) serializable;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = this.c;
                if (booleanValue) {
                    SharedPreferences.Editor edit = pq7.v1(i).d4.edit();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        Long l = (Long) obj6;
                        long longValue = l.longValue();
                        long P1 = pq7.v1(i).P1(longValue);
                        if (P1 <= 0 && longValue > 0) {
                            P1 = km3.j(pq7.v1(i).S2(longValue));
                        }
                        edit.putLong(j19.n(longValue, "ask_paid_message_", "_price"), P1);
                        ygb.v(i, false).O.put(l, Long.valueOf(System.currentTimeMillis()));
                    }
                    edit.apply();
                }
                mg mgVar = new mg(i, this.b, h8cVar, kycVar, activity, arrayList, hashMap);
                if (!ygb.v(i, false).e) {
                    ygb v = ygb.v(i, false);
                    v.e = false;
                    v.n(mgVar, false, true);
                    v.e = true;
                    return;
                }
                mgVar.run();
                return;
            case 1:
                qk2 qk2Var = (qk2) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) obj3;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj2;
                String str = (String) serializable;
                int intValue = ((Integer) obj).intValue();
                boolean[] zArr = new boolean[1];
                if ((tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                    z = true;
                }
                long j = qk2Var.Q;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = qk2Var.H;
                long j2 = this.b;
                yj2 yj2Var = new yj2(qk2Var, j2, j, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, intValue, zArr, j2);
                yj2Var.b1 = new zj2(qk2Var, intValue, j2, this.c, z, zArr);
                qk2Var.presentFragment(yj2Var);
                return;
            default:
                Boolean bool = (Boolean) obj;
                String str2 = LaunchActivity.J1;
                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                int i3 = this.c;
                tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(i3).r1(this.b);
                tLMethod_messages_toggleBotInAttachMenu.enabled = true;
                tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new qv((LaunchActivity) obj5, i3, (gq3) obj4, (e) obj3, (TLRPC.User) obj2, (String) serializable), 66);
                return;
        }
    }

    public hg(qk2 qk2Var, long j, int i, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.d = qk2Var;
        this.b = j;
        this.c = i;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.g = tL_chatBannedRights;
        this.h = str;
    }

    public hg(LaunchActivity launchActivity, int i, long j, gq3 gq3Var, e eVar, TLRPC.User user, String str) {
        this.d = launchActivity;
        this.c = i;
        this.b = j;
        this.e = gq3Var;
        this.f = eVar;
        this.g = user;
        this.h = str;
    }
}
