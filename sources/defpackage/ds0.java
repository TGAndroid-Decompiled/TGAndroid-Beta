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
public final class ds0 implements Runnable {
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

    public ds0(hd hdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, kqb kqbVar, bu0 bu0Var, p pVar) {
        this.d = hdVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = kqbVar;
        this.r = bu0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        t55 t55Var;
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
                new ls0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (kqb) obj4, (bu0) obj2, (p) obj).show();
                return;
            case 1:
                x55 x55Var = (x55) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                z35 z35Var = (z35) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                ze2 ze2Var = (ze2) obj;
                x55Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = x55.f(z35Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, x55Var.f.getCurrentTime());
                    z35Var = z35Var;
                    h = null;
                    t55Var = new t55(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    z35Var = z35Var;
                    h = x55.h("decode request", e);
                    t55Var = null;
                    gl.d3(new pe(x55Var, t55Var, ze2Var, h, this.b, this.c, z35Var, (byte) 1));
                    return;
                }
                gl.d3(new pe(x55Var, t55Var, ze2Var, h, this.b, this.c, z35Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                ax5 ax5Var = (ax5) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((hd) obj6).dismiss();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        ax5Var.a(ce7.s1(k5Var.a).j1(y57.B1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    cx5.C1 = joinaspeers.peers;
                    long j = this.b;
                    cx5.E1 = j;
                    cx5.D1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    cx5.F1 = i;
                    ce7.s1(i).c4(joinaspeers.chats, false);
                    ce7.s1(k5Var.a).j4(joinaspeers.users, false);
                    cx5.G0(context, j, joinaspeers.peers, eVar, this.c, peer, ax5Var);
                    return;
                }
                return;
        }
    }

    public ds0(hd hdVar, TLObject tLObject, k5 k5Var, ax5 ax5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = hdVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = ax5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public ds0(x55 x55Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, z35 z35Var, String str, byte[] bArr, ze2 ze2Var, long j, int i) {
        this.d = x55Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = z35Var;
        this.n = str;
        this.r = bArr;
        this.s = ze2Var;
        this.b = j;
        this.c = i;
    }
}
