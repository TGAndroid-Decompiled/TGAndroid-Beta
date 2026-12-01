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
public final class ps0 implements Runnable {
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

    public ps0(hd hdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, ysb ysbVar, nu0 nu0Var, p pVar) {
        this.d = hdVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = ysbVar;
        this.r = nu0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        u75 u75Var;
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
                ((hd) obj6).dismiss();
                new xs0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (ysb) obj4, (nu0) obj2, (p) obj).show();
                return;
            case 1:
                y75 y75Var = (y75) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                s55 s55Var = (s55) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                tf2 tf2Var = (tf2) obj;
                y75Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = y75.f(s55Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, y75Var.f.getCurrentTime());
                    s55Var = s55Var;
                    h = null;
                    u75Var = new u75(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    s55Var = s55Var;
                    h = y75.h("decode request", e);
                    u75Var = null;
                    gl.d3(new pe(y75Var, u75Var, tf2Var, h, this.b, this.c, s55Var, (byte) 1));
                    return;
                }
                gl.d3(new pe(y75Var, u75Var, tf2Var, h, this.b, this.c, s55Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                cz5 cz5Var = (cz5) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((hd) obj6).dismiss();
                } catch (Exception e3) {
                    ae4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        cz5Var.a(fg7.s1(k5Var.a).j1(a87.B1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    ez5.y1 = joinaspeers.peers;
                    long j = this.b;
                    ez5.A1 = j;
                    ez5.z1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    ez5.B1 = i;
                    fg7.s1(i).c4(joinaspeers.chats, false);
                    fg7.s1(k5Var.a).j4(joinaspeers.users, false);
                    ez5.A0(context, j, joinaspeers.peers, eVar, this.c, peer, cz5Var);
                    return;
                }
                return;
        }
    }

    public ps0(hd hdVar, TLObject tLObject, k5 k5Var, cz5 cz5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = hdVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = cz5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public ps0(y75 y75Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, s55 s55Var, String str, byte[] bArr, tf2 tf2Var, long j, int i) {
        this.d = y75Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = s55Var;
        this.n = str;
        this.r = bArr;
        this.s = tf2Var;
        this.b = j;
        this.c = i;
    }
}
