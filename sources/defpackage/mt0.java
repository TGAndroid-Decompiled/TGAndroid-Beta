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
public final class mt0 implements Runnable {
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

    public mt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, iwb iwbVar, kv0 kv0Var, p pVar) {
        this.d = deVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = iwbVar;
        this.r = kv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        String h;
        ia5 ia5Var;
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
                ((de) obj6).dismiss();
                new ut0((Context) obj3, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj5)[0], null, (iwb) obj4, (kv0) obj2, (p) obj).show();
                return;
            case 1:
                ma5 ma5Var = (ma5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj3;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                h85 h85Var = (h85) obj5;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                pg2 pg2Var = (pg2) obj;
                ma5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = ma5.f(h85Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, ma5Var.f.getCurrentTime());
                    h85Var = h85Var;
                    h = null;
                    ia5Var = new ia5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    h85Var = h85Var;
                    h = ma5.h("decode request", e);
                    ia5Var = null;
                    bm.f3(new lf(ma5Var, ia5Var, pg2Var, h, this.b, this.c, h85Var, (byte) 1));
                    return;
                }
                bm.f3(new lf(ma5Var, ia5Var, pg2Var, h, this.b, this.c, h85Var, (byte) 1));
                return;
            default:
                k5 k5Var = (k5) obj5;
                p16 p16Var = (p16) obj4;
                Context context = (Context) obj3;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((de) obj6).dismiss();
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() == 1) {
                        p16Var.a(xi7.s1(k5Var.a).j1(pa7.C1(joinaspeers.peers.get(0))), false, false, false);
                        return;
                    }
                    r16.y1 = joinaspeers.peers;
                    long j = this.b;
                    r16.A1 = j;
                    r16.z1 = SystemClock.elapsedRealtime();
                    int i = k5Var.a;
                    r16.B1 = i;
                    xi7.s1(i).d4(joinaspeers.chats, false);
                    xi7.s1(k5Var.a).k4(joinaspeers.users, false);
                    r16.A0(context, j, joinaspeers.peers, eVar, this.c, peer, p16Var);
                    return;
                }
                return;
        }
    }

    public mt0(de deVar, TLObject tLObject, k5 k5Var, p16 p16Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = deVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = p16Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public mt0(ma5 ma5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, h85 h85Var, String str, byte[] bArr, pg2 pg2Var, long j, int i) {
        this.d = ma5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = h85Var;
        this.n = str;
        this.r = bArr;
        this.s = pg2Var;
        this.b = j;
        this.c = i;
    }
}
