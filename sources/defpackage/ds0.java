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

    public ds0(id idVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, trb trbVar, bu0 bu0Var, p pVar) {
        this.d = idVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = trbVar;
        this.r = bu0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        w65 w65Var;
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
                ((id) obj6).dismiss();
                new ls0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (trb) obj4, (bu0) obj2, (p) obj).show();
                return;
            case 1:
                a75 a75Var = (a75) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                u45 u45Var = (u45) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                af2 af2Var = (af2) obj;
                a75Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = a75.f(u45Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, a75Var.f.getCurrentTime());
                    u45Var = u45Var;
                    h = null;
                    w65Var = new w65(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    u45Var = u45Var;
                    h = a75.h("decode request", e);
                    w65Var = null;
                    hl.d3(new qe(a75Var, w65Var, af2Var, h, this.b, this.c, u45Var, (byte) 1));
                    return;
                }
                hl.d3(new qe(a75Var, w65Var, af2Var, h, this.b, this.c, u45Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                dy5 dy5Var = (dy5) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((id) obj6).dismiss();
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        dy5Var.a(ef7.s1(k5Var.a).j1(a77.B1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    fy5.C1 = joinaspeers.peers;
                    long j = this.b;
                    fy5.E1 = j;
                    fy5.D1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    fy5.F1 = i;
                    ef7.s1(i).c4(joinaspeers.chats, false);
                    ef7.s1(k5Var.a).j4(joinaspeers.users, false);
                    fy5.G0(context, j, joinaspeers.peers, eVar, this.c, peer, dy5Var);
                    return;
                }
                return;
        }
    }

    public ds0(id idVar, TLObject tLObject, k5 k5Var, dy5 dy5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = idVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = dy5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public ds0(a75 a75Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, u45 u45Var, String str, byte[] bArr, af2 af2Var, long j, int i) {
        this.d = a75Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = u45Var;
        this.n = str;
        this.r = bArr;
        this.s = af2Var;
        this.b = j;
        this.c = i;
    }
}
