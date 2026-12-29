package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class mk1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public mk1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        o2c o2cVar;
        int i = 0;
        switch (this.a) {
            case 0:
                nm.h3(new li7((zk1) this.c, tL_error, tLObject, (TwoStepVerificationActivity) this.d, this.b, (byte) 6));
                return;
            case 1:
                nm.h3(new di((oe2) this.c, this.b, tLObject, (bbe) this.d, (byte) 12));
                return;
            case 2:
                nm.h3(new li7((lm3) this.c, tL_error, tLObject, (String) this.d, this.b, (byte) 8));
                return;
            case 3:
                nm.h3(new di((d04) this.c, tLObject, (String) this.d, this.b, (byte) 16));
                return;
            case 4:
                nm.h3(new di((og5) this.c, tLObject, (dxb) this.d, this.b, (byte) 19));
                return;
            case 5:
                sr6 sr6Var = (sr6) this.c;
                o2c o2cVar2 = (o2c) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    ned nedVar = (ned) tLObject;
                    if (nedVar.invites.size() > 0 && o2cVar2 != null) {
                        while (i < nedVar.invites.size()) {
                            if (nedVar.invites.get(i).link.equals(o2cVar2.link)) {
                                o2cVar = nedVar.invites.remove(i);
                                nm.h3(new hr6(sr6Var, o2cVar, tL_error, tLObject, z, (byte) 1));
                                return;
                            }
                            i++;
                        }
                    }
                }
                o2cVar = null;
                nm.h3(new hr6(sr6Var, o2cVar, tL_error, tLObject, z, (byte) 1));
                return;
            case 6:
                nm.h3(new di((zz6) this.c, tL_error, tLObject, (String) this.d, this.b));
                return;
            case 7:
                nm.h3(new di((zz6) this.c, tLObject, (SharedPreferences) this.d, this.b, (byte) 26));
                return;
            case 8:
                mk7 mk7Var = (mk7) this.c;
                mk7Var.getClass();
                nm.h3(new di(mk7Var, tLObject, this.b, (awd) this.d, (byte) 28));
                return;
            case 9:
                nm.h3(new kz6((mk7) this.c, this.b, (oc8) this.d, (byte) 2));
                return;
            case 10:
                nm.h3(new pj7((qj7) this.c, (int[]) this.d, tLObject, this.b, (byte) 0));
                return;
            case 11:
                nm.h3(new pj7((dv7) this.c, (String) this.d, tLObject, this.b, (byte) 2));
                return;
            case 12:
                ov7 ov7Var = (ov7) this.c;
                boolean z2 = this.b;
                ov7Var.getClass();
                nm.h3(new pj7((Object) ov7Var, tLObject, (Object) ((ao1) this.d), z2, (byte) 4));
                return;
            case 13:
                nm.h3(new li7((m) this.c, tL_error, this.b, tLObject, (String) this.d, (byte) 16));
                return;
            case 14:
                q5a q5aVar = (q5a) this.c;
                String str = (String) this.d;
                boolean z3 = this.b;
                sp6 sp6Var = q5aVar.h;
                ArrayList arrayList = q5aVar.g;
                int i2 = q5aVar.m;
                if (tL_error == null) {
                    g9d g9dVar = (g9d) tLObject;
                    q5aVar.n = str.toLowerCase();
                    mk7.w1(i2).o4(g9dVar.users, false);
                    mk7.w1(i2).h4(g9dVar.chats, false);
                    arrayList.clear();
                    sp6Var.b();
                    arrayList.addAll(g9dVar.participants);
                    long e = t9f.h(i2).e();
                    int size = g9dVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i);
                        long G1 = dc7.G1(channelParticipant.peer);
                        if (!z3 && G1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            sp6Var.k(G1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 15:
                Utilities.d.b(new li7((yua) this.c, this.b, tLObject, tL_error, (tua) this.d));
                return;
            default:
                nm.h3(new pj7((beb) this.c, tLObject, this.b, (ze) this.d));
                return;
        }
    }

    public mk1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
