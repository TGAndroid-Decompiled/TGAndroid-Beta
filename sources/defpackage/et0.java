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
public final class et0 implements Runnable {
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

    public et0(ie ieVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, wqb wqbVar, bv0 bv0Var, p pVar) {
        this.d = ieVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = wqbVar;
        this.r = bv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        o65 o65Var;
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
                ((ie) obj6).dismiss();
                new mt0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (wqb) obj4, (bv0) obj2, (p) obj).show();
                return;
            case 1:
                s65 s65Var = (s65) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                v45 v45Var = (v45) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                wf2 wf2Var = (wf2) obj;
                s65Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = s65.f(v45Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, s65Var.f.getCurrentTime());
                    v45Var = v45Var;
                    h = null;
                    o65Var = new o65(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    v45Var = v45Var;
                    h = s65.h("decode request", e);
                    o65Var = null;
                    hm.c3(new rf(s65Var, o65Var, wf2Var, h, this.b, this.c, v45Var, (byte) 1));
                    return;
                }
                hm.c3(new rf(s65Var, o65Var, wf2Var, h, this.b, this.c, v45Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                vx5 vx5Var = (vx5) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((ie) obj6).dismiss();
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        vx5Var.a(ye7.t1(k5Var.a).k1(s67.B1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    xx5.C1 = joinaspeers.peers;
                    long j = this.b;
                    xx5.E1 = j;
                    xx5.D1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    xx5.F1 = i;
                    ye7.t1(i).d4(joinaspeers.chats, false);
                    ye7.t1(k5Var.a).k4(joinaspeers.users, false);
                    xx5.G0(context, j, joinaspeers.peers, eVar, this.c, peer, vx5Var);
                    return;
                }
                return;
        }
    }

    public et0(ie ieVar, TLObject tLObject, k5 k5Var, vx5 vx5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = ieVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = vx5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public et0(s65 s65Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, v45 v45Var, String str, byte[] bArr, wf2 wf2Var, long j, int i) {
        this.d = s65Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = v45Var;
        this.n = str;
        this.r = bArr;
        this.s = wf2Var;
        this.b = j;
        this.c = i;
    }
}
