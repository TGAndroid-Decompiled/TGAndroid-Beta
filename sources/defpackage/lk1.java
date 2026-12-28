package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class lk1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public lk1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xzb xzbVar;
        int i = 0;
        switch (this.a) {
            case 0:
                nm.h3(new gh7((yk1) this.c, tL_error, tLObject, (TwoStepVerificationActivity) this.d, this.b, (byte) 6));
                return;
            case 1:
                nm.h3(new di((ne2) this.c, this.b, tLObject, (e8e) this.d, (byte) 12));
                return;
            case 2:
                nm.h3(new gh7((km3) this.c, tL_error, tLObject, (String) this.d, this.b, (byte) 8));
                return;
            case 3:
                nm.h3(new di((c04) this.c, tLObject, (String) this.d, this.b, (byte) 16));
                return;
            case 4:
                nm.h3(new di((mg5) this.c, tLObject, (vub) this.d, this.b, (byte) 19));
                return;
            case 5:
                xq6 xq6Var = (xq6) this.c;
                xzb xzbVar2 = (xzb) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    tbd tbdVar = (tbd) tLObject;
                    if (tbdVar.invites.size() > 0 && xzbVar2 != null) {
                        while (i < tbdVar.invites.size()) {
                            if (tbdVar.invites.get(i).link.equals(xzbVar2.link)) {
                                xzbVar = tbdVar.invites.remove(i);
                                nm.h3(new mq6(xq6Var, xzbVar, tL_error, tLObject, z, (byte) 1));
                                return;
                            }
                            i++;
                        }
                    }
                }
                xzbVar = null;
                nm.h3(new mq6(xq6Var, xzbVar, tL_error, tLObject, z, (byte) 1));
                return;
            case 6:
                nm.h3(new di((sy6) this.c, tL_error, tLObject, (String) this.d, this.b));
                return;
            case 7:
                nm.h3(new di((sy6) this.c, tLObject, (SharedPreferences) this.d, this.b, (byte) 26));
                return;
            case 8:
                gj7 gj7Var = (gj7) this.c;
                gj7Var.getClass();
                nm.h3(new di(gj7Var, tLObject, this.b, (ftd) this.d, (byte) 28));
                return;
            case 9:
                nm.h3(new dy6((gj7) this.c, this.b, (wu7) this.d, (byte) 2));
                return;
            case 10:
                nm.h3(new ki7((li7) this.c, (int[]) this.d, tLObject, this.b, (byte) 0));
                return;
            case 11:
                nm.h3(new ki7((yt7) this.c, (String) this.d, tLObject, this.b, (byte) 2));
                return;
            case 12:
                gu7 gu7Var = (gu7) this.c;
                boolean z2 = this.b;
                gu7Var.getClass();
                nm.h3(new ki7((Object) gu7Var, tLObject, (Object) ((zn1) this.d), z2, (byte) 4));
                return;
            case 13:
                nm.h3(new gh7((m) this.c, tL_error, this.b, tLObject, (String) this.d, (byte) 16));
                return;
            case 14:
                v3a v3aVar = (v3a) this.c;
                String str = (String) this.d;
                boolean z3 = this.b;
                xo6 xo6Var = v3aVar.h;
                ArrayList arrayList = v3aVar.g;
                int i2 = v3aVar.m;
                if (tL_error == null) {
                    m6d m6dVar = (m6d) tLObject;
                    v3aVar.n = str.toLowerCase();
                    gj7.w1(i2).q4(m6dVar.users, false);
                    gj7.w1(i2).j4(m6dVar.chats, false);
                    arrayList.clear();
                    xo6Var.b();
                    arrayList.addAll(m6dVar.participants);
                    long e = b6f.h(i2).e();
                    int size = m6dVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i);
                        long G1 = xa7.G1(channelParticipant.peer);
                        if (!z3 && G1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            xo6Var.k(G1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 15:
                Utilities.d.b(new gh7((eta) this.c, this.b, tLObject, tL_error, (zsa) this.d));
                return;
            default:
                nm.h3(new ki7((icb) this.c, tLObject, this.b, (ze) this.d));
                return;
        }
    }

    public lk1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
