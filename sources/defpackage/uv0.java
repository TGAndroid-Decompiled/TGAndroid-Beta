package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class uv0 implements oo7, vl3 {
    public final zw0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final xw0 e;

    public uv0(zw0 zw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, xw0 xw0Var) {
        this.a = zw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = xw0Var;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            zw0 zw0Var = this.a;
            xi7.s1(zw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = xi7.n1(zw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tL_messages_sendBotRequestedPeer.requested_peers.add(xi7.s1(zw0Var.N).j1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(zw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new tc((byte) 0), new mv0(zw0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            zw0 zw0Var = this.a;
            xi7.s1(zw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = xi7.n1(zw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((ll7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(xi7.s1(zw0Var.N).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(zw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new tc((byte) 0), new mv0(zw0Var, this.e, str, (byte) 1));
        }
        bm3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(bm3 bm3Var) {
        return false;
    }
}
