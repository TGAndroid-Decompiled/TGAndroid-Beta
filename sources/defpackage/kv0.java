package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class kv0 implements bn7, ll3 {
    public final pw0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final nw0 e;

    public kv0(pw0 pw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, nw0 nw0Var) {
        this.a = pw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = nw0Var;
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
            pw0 pw0Var = this.a;
            kh7.s1(pw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = kh7.n1(pw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tL_messages_sendBotRequestedPeer.requested_peers.add(kh7.s1(pw0Var.N).j1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(pw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new qc((byte) 0), new cv0(pw0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            pw0 pw0Var = this.a;
            kh7.s1(pw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = kh7.n1(pw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((zj7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(kh7.s1(pw0Var.N).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(pw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new qc((byte) 0), new cv0(pw0Var, this.e, str, (byte) 1));
        }
        rl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }
}
