package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class pv0 implements hn7, rl3 {
    public final uw0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final sw0 e;

    public pv0(uw0 uw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, sw0 sw0Var) {
        this.a = uw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = sw0Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            uw0 uw0Var = this.a;
            qh7.s1(uw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = qh7.n1(uw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tL_messages_sendBotRequestedPeer.requested_peers.add(qh7.s1(uw0Var.N).j1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(uw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new sc((byte) 0), new hv0(uw0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            uw0 uw0Var = this.a;
            qh7.s1(uw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = qh7.n1(uw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((fk7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(qh7.s1(uw0Var.N).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(uw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new sc((byte) 0), new hv0(uw0Var, this.e, str, (byte) 1));
        }
        xl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }
}
