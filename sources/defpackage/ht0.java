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
public final class ht0 implements Runnable {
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

    public ht0(wd wdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, nvb nvbVar, fv0 fv0Var, p pVar) {
        this.d = wdVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = nvbVar;
        this.r = fv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        d95 d95Var;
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
                ((wd) obj6).dismiss();
                new pt0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (nvb) obj4, (fv0) obj2, (p) obj).show();
                return;
            case 1:
                h95 h95Var = (h95) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                b75 b75Var = (b75) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                lg2 lg2Var = (lg2) obj;
                h95Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = h95.f(b75Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, h95Var.f.getCurrentTime());
                    b75Var = b75Var;
                    h = null;
                    d95Var = new d95(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    b75Var = b75Var;
                    h = h95.h("decode request", e);
                    d95Var = null;
                    ul.e3(new ef(h95Var, d95Var, lg2Var, h, this.b, this.c, b75Var, (byte) 1));
                    return;
                }
                ul.e3(new ef(h95Var, d95Var, lg2Var, h, this.b, this.c, b75Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                l06 l06Var = (l06) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((wd) obj6).dismiss();
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        l06Var.a(qh7.s1(k5Var.a).j1(k97.C1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    n06.y1 = joinaspeers.peers;
                    long j = this.b;
                    n06.A1 = j;
                    n06.z1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    n06.B1 = i;
                    qh7.s1(i).d4(joinaspeers.chats, false);
                    qh7.s1(k5Var.a).k4(joinaspeers.users, false);
                    n06.A0(context, j, joinaspeers.peers, eVar, this.c, peer, l06Var);
                    return;
                }
                return;
        }
    }

    public ht0(wd wdVar, TLObject tLObject, k5 k5Var, l06 l06Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = wdVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = l06Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public ht0(h95 h95Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, b75 b75Var, String str, byte[] bArr, lg2 lg2Var, long j, int i) {
        this.d = h95Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = b75Var;
        this.n = str;
        this.r = bArr;
        this.s = lg2Var;
        this.b = j;
        this.c = i;
    }
}
