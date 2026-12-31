package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class vj1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public vj1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        kxb kxbVar;
        int i = 0;
        switch (this.a) {
            case 0:
                pm.h3(new sd7((gk1) this.c, jxbVar, tLObject, (TwoStepVerificationActivity) this.d, this.b, (byte) 6));
                return;
            case 1:
                pm.h3(new gi((ed2) this.c, this.b, tLObject, (cke) this.d, (byte) 12));
                return;
            case 2:
                pm.h3(new sd7((vk3) this.c, jxbVar, tLObject, (String) this.d, this.b, (byte) 8));
                return;
            case 3:
                pm.h3(new gi((my3) this.c, tLObject, (String) this.d, this.b, (byte) 16));
                return;
            case 4:
                pm.h3(new gi((rd5) this.c, tLObject, (lqb) this.d, this.b, (byte) 19));
                return;
            case 5:
                zn6 zn6Var = (zn6) this.c;
                kxb kxbVar2 = (kxb) this.d;
                boolean z = this.b;
                if (jxbVar == null) {
                    umd umdVar = (umd) tLObject;
                    if (umdVar.invites.size() > 0 && kxbVar2 != null) {
                        while (i < umdVar.invites.size()) {
                            if (umdVar.invites.get(i).link.equals(kxbVar2.link)) {
                                kxbVar = umdVar.invites.remove(i);
                                pm.h3(new tn6(zn6Var, kxbVar, jxbVar, tLObject, z, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                kxbVar = null;
                pm.h3(new tn6(zn6Var, kxbVar, jxbVar, tLObject, z, (byte) 0));
                return;
            case 6:
                pm.h3(new gi((cw6) this.c, jxbVar, tLObject, (String) this.d, this.b));
                return;
            case 7:
                pm.h3(new gi((cw6) this.c, tLObject, (SharedPreferences) this.d, this.b, (byte) 26));
                return;
            case 8:
                gg7 gg7Var = (gg7) this.c;
                gg7Var.getClass();
                pm.h3(new gi(gg7Var, tLObject, this.b, (c5e) this.d, (byte) 28));
                return;
            case 9:
                pm.h3(new pv6((gg7) this.c, this.b, (y78) this.d, (byte) 2));
                return;
            case 10:
                pm.h3(new jf7((kf7) this.c, (int[]) this.d, tLObject, this.b, (byte) 0));
                return;
            case 11:
                pm.h3(new jf7((wq7) this.c, (String) this.d, tLObject, this.b, (byte) 2));
                return;
            case 12:
                sca scaVar = (sca) this.c;
                boolean z2 = this.b;
                scaVar.getClass();
                pm.h3(new jf7((Object) scaVar, tLObject, (Object) ((bn1) this.d), z2, (byte) 4));
                return;
            case 13:
                pm.h3(new sd7((m) this.c, jxbVar, this.b, tLObject, (String) this.d, (byte) 16));
                return;
            case 14:
                sz9 sz9Var = (sz9) this.c;
                String str = (String) this.d;
                boolean z3 = this.b;
                bm6 bm6Var = sz9Var.h;
                ArrayList arrayList = sz9Var.g;
                int i2 = sz9Var.m;
                if (jxbVar == null) {
                    ihd ihdVar = (ihd) tLObject;
                    sz9Var.n = str.toLowerCase();
                    gg7.w1(i2).o4(ihdVar.users, false);
                    gg7.w1(i2).h4(ihdVar.chats, false);
                    arrayList.clear();
                    bm6Var.b();
                    arrayList.addAll(ihdVar.participants);
                    long e = zhf.h(i2).e();
                    int size = ihdVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i);
                        long G1 = z77.G1(channelParticipant.peer);
                        if (!z3 && G1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            bm6Var.k(G1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 15:
                Utilities.d.b(new sd7((hoa) this.c, this.b, tLObject, jxbVar, (coa) this.d));
                return;
            default:
                pm.h3(new jf7((a7b) this.c, tLObject, this.b, (bf) this.d));
                return;
        }
    }

    public vj1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
