package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class ct0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public ct0(qd qdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, hvb hvbVar, av0 av0Var, p pVar) {
        this.d = qdVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = hvbVar;
        this.r = av0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        x85 x85Var;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.e;
        Object obj4 = this.n;
        Object obj5 = this.h;
        TLObject tLObject = this.f;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ((qd) obj6).dismiss();
                new kt0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (hvb) obj4, (av0) obj2, (p) obj).show();
                return;
            case 1:
                b95 b95Var = (b95) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                v65 v65Var = (v65) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                gg2 gg2Var = (gg2) obj;
                b95Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = b95.f(v65Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, b95Var.f.getCurrentTime());
                    v65Var = v65Var;
                    h = null;
                    x85Var = new x85(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    v65Var = v65Var;
                    h = b95.h("decode request", e);
                    x85Var = null;
                    pl.e3(new ye(b95Var, x85Var, gg2Var, h, this.b, this.c, v65Var, (byte) 1));
                    return;
                }
                pl.e3(new ye(b95Var, x85Var, gg2Var, h, this.b, this.c, v65Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                g06 g06Var = (g06) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((qd) obj6).dismiss();
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        g06Var.a(kh7.s1(k5Var.a).j1(e97.C1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    i06.y1 = joinaspeers.peers;
                    long j = this.b;
                    i06.A1 = j;
                    i06.z1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    i06.B1 = i;
                    kh7.s1(i).d4(joinaspeers.chats, false);
                    kh7.s1(k5Var.a).k4(joinaspeers.users, false);
                    i06.A0(context, j, joinaspeers.peers, eVar, this.c, peer, g06Var);
                    return;
                }
                return;
        }
    }

    public ct0(qd qdVar, TLObject tLObject, k5 k5Var, g06 g06Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = qdVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = g06Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public ct0(b95 b95Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, v65 v65Var, String str, byte[] bArr, gg2 gg2Var, long j, int i) {
        this.d = b95Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = v65Var;
        this.n = str;
        this.r = bArr;
        this.s = gg2Var;
        this.b = j;
        this.c = i;
    }
}
