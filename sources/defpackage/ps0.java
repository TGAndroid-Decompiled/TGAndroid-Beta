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

    public ps0(hd hdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, atb atbVar, nu0 nu0Var, p pVar) {
        this.d = hdVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = atbVar;
        this.r = nu0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        t75 t75Var;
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
                new xs0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (atb) obj4, (nu0) obj2, (p) obj).show();
                return;
            case 1:
                x75 x75Var = (x75) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                r55 r55Var = (r55) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                tf2 tf2Var = (tf2) obj;
                x75Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = x75.f(r55Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, x75Var.f.getCurrentTime());
                    r55Var = r55Var;
                    h = null;
                    t75Var = new t75(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    r55Var = r55Var;
                    h = x75.h("decode request", e);
                    t75Var = null;
                    gl.d3(new pe(x75Var, t75Var, tf2Var, h, this.b, this.c, r55Var, (byte) 1));
                    return;
                }
                gl.d3(new pe(x75Var, t75Var, tf2Var, h, this.b, this.c, r55Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                bz5 bz5Var = (bz5) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((hd) obj6).dismiss();
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        bz5Var.a(fg7.s1(k5Var.a).j1(z77.B1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    dz5.y1 = joinaspeers.peers;
                    long j = this.b;
                    dz5.A1 = j;
                    dz5.z1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    dz5.B1 = i;
                    fg7.s1(i).c4(joinaspeers.chats, false);
                    fg7.s1(k5Var.a).j4(joinaspeers.users, false);
                    dz5.A0(context, j, joinaspeers.peers, eVar, this.c, peer, bz5Var);
                    return;
                }
                return;
        }
    }

    public ps0(hd hdVar, TLObject tLObject, k5 k5Var, bz5 bz5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = hdVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = bz5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public ps0(x75 x75Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, r55 r55Var, String str, byte[] bArr, tf2 tf2Var, long j, int i) {
        this.d = x75Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = r55Var;
        this.n = str;
        this.r = bArr;
        this.s = tf2Var;
        this.b = j;
        this.c = i;
    }
}
