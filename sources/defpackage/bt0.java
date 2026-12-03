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
public final class bt0 implements Runnable {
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

    public bt0(pd pdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, rtb rtbVar, zu0 zu0Var, p pVar) {
        this.d = pdVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = rtbVar;
        this.r = zu0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        n85 n85Var;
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
                ((pd) obj6).dismiss();
                new jt0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (rtb) obj4, (zu0) obj2, (p) obj).show();
                return;
            case 1:
                r85 r85Var = (r85) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                l65 l65Var = (l65) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                gg2 gg2Var = (gg2) obj;
                r85Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = r85.f(l65Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, r85Var.f.getCurrentTime());
                    l65Var = l65Var;
                    h = null;
                    n85Var = new n85(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    l65Var = l65Var;
                    h = r85.h("decode request", e);
                    n85Var = null;
                    ol.d3(new xe(r85Var, n85Var, gg2Var, h, this.b, this.c, l65Var, (byte) 1));
                    return;
                }
                ol.d3(new xe(r85Var, n85Var, gg2Var, h, this.b, this.c, l65Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                vz5 vz5Var = (vz5) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((pd) obj6).dismiss();
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        vz5Var.a(yg7.s1(k5Var.a).j1(s87.B1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    xz5.y1 = joinaspeers.peers;
                    long j = this.b;
                    xz5.A1 = j;
                    xz5.z1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    xz5.B1 = i;
                    yg7.s1(i).b4(joinaspeers.chats, false);
                    yg7.s1(k5Var.a).i4(joinaspeers.users, false);
                    xz5.A0(context, j, joinaspeers.peers, eVar, this.c, peer, vz5Var);
                    return;
                }
                return;
        }
    }

    public bt0(pd pdVar, TLObject tLObject, k5 k5Var, vz5 vz5Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = pdVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = vz5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public bt0(r85 r85Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, l65 l65Var, String str, byte[] bArr, gg2 gg2Var, long j, int i) {
        this.d = r85Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = l65Var;
        this.n = str;
        this.r = bArr;
        this.s = gg2Var;
        this.b = j;
        this.c = i;
    }
}
