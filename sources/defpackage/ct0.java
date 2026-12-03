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
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public ct0(qd qdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, stb stbVar, av0 av0Var, p pVar) {
        this.d = qdVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = stbVar;
        this.r = av0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        p85 p85Var;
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
                new kt0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (stb) obj4, (av0) obj2, (p) obj).show();
                return;
            case 1:
                t85 t85Var = (t85) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                n65 n65Var = (n65) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                hg2 hg2Var = (hg2) obj;
                t85Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = t85.f(n65Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, t85Var.f.getCurrentTime());
                    n65Var = n65Var;
                    h = null;
                    p85Var = new p85(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    n65Var = n65Var;
                    h = t85.h("decode request", e);
                    p85Var = null;
                    pl.e3(new ye(t85Var, p85Var, hg2Var, h, this.b, this.c, n65Var, (byte) 1));
                    return;
                }
                pl.e3(new ye(t85Var, p85Var, hg2Var, h, this.b, this.c, n65Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                xz5 xz5Var = (xz5) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((qd) obj6).dismiss();
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        xz5Var.a(ah7.s1(k5Var.a).j1(u87.C1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    zz5.y1 = joinaspeers.peers;
                    long j = this.b;
                    zz5.A1 = j;
                    zz5.z1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    zz5.B1 = i;
                    ah7.s1(i).d4(joinaspeers.chats, false);
                    ah7.s1(k5Var.a).k4(joinaspeers.users, false);
                    zz5.A0(context, j, joinaspeers.peers, eVar, this.c, peer, xz5Var);
                    return;
                }
                return;
        }
    }

    public ct0(qd qdVar, TLObject tLObject, k5 k5Var, xz5 xz5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = qdVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = xz5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public ct0(t85 t85Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, n65 n65Var, String str, byte[] bArr, hg2 hg2Var, long j, int i) {
        this.d = t85Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = n65Var;
        this.n = str;
        this.r = bArr;
        this.s = hg2Var;
        this.b = j;
        this.c = i;
    }
}
