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
public final class ff implements cqc {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Serializable h;

    public ff(int i, long j, k0c k0cVar, cqc cqcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.c = i;
        this.d = arrayList;
        this.b = j;
        this.e = activity;
        this.f = k0cVar;
        this.g = cqcVar;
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
                k0c k0cVar = (k0c) obj3;
                cqc cqcVar = (cqc) obj2;
                HashMap hashMap = (HashMap) serializable;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = this.c;
                if (booleanValue) {
                    SharedPreferences.Editor edit = pk7.u1(i).a4.edit();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        Long l = (Long) obj6;
                        long longValue = l.longValue();
                        long O1 = pk7.u1(i).O1(longValue);
                        if (O1 <= 0 && longValue > 0) {
                            O1 = qi3.j(pk7.u1(i).Q2(longValue));
                        }
                        edit.putLong(vu8.n(longValue, "ask_paid_message_", "_price"), O1);
                        a9b.v(i, false).O.put(l, Long.valueOf(System.currentTimeMillis()));
                    }
                    edit.apply();
                }
                lf lfVar = new lf(i, this.b, k0cVar, cqcVar, activity, arrayList, hashMap);
                if (!a9b.v(i, false).e) {
                    a9b v = a9b.v(i, false);
                    v.e = false;
                    v.n(lfVar, false, true);
                    v.e = true;
                    return;
                }
                lfVar.run();
                return;
            case 1:
                ji2 ji2Var = (ji2) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) obj3;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj2;
                String str = (String) serializable;
                int intValue = ((Integer) obj).intValue();
                boolean[] zArr = new boolean[1];
                if ((tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                    z = true;
                }
                long j = ji2Var.N;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = ji2Var.E;
                long j2 = this.b;
                rh2 rh2Var = new rh2(ji2Var, j2, j, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, intValue, zArr, j2);
                rh2Var.Y0 = new sh2(ji2Var, intValue, j2, this.c, z, zArr);
                ji2Var.presentFragment(rh2Var);
                return;
            default:
                Boolean bool = (Boolean) obj;
                String str2 = LaunchActivity.G1;
                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                int i3 = this.c;
                tLMethod_messages_toggleBotInAttachMenu.bot = pk7.u1(i3).q1(this.b);
                tLMethod_messages_toggleBotInAttachMenu.enabled = true;
                tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new ou((LaunchActivity) obj5, i3, (om3) obj4, (e) obj3, (TLRPC.User) obj2, (String) serializable), 66);
                return;
        }
    }

    public ff(ji2 ji2Var, long j, int i, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.d = ji2Var;
        this.b = j;
        this.c = i;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.g = tL_chatBannedRights;
        this.h = str;
    }

    public ff(LaunchActivity launchActivity, int i, long j, om3 om3Var, e eVar, TLRPC.User user, String str) {
        this.d = launchActivity;
        this.c = i;
        this.b = j;
        this.e = om3Var;
        this.f = eVar;
        this.g = user;
        this.h = str;
    }
}
