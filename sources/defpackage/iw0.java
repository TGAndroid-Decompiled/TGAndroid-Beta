package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class iw0 implements yu7, vo3 {
    public final nx0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final kx0 e;

    public iw0(nx0 nx0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, kx0 kx0Var) {
        this.a = nx0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = kx0Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            nx0 nx0Var = this.a;
            ep7.s1(nx0Var.Q);
            tL_messages_sendBotRequestedPeer.peer = ep7.n1(nx0Var.b0);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tL_messages_sendBotRequestedPeer.requested_peers.add(ep7.s1(nx0Var.Q).j1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(nx0Var.Q).sendRequestTyped(tL_messages_sendBotRequestedPeer, new tc((byte) 0), new aw0(nx0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            nx0 nx0Var = this.a;
            ep7.s1(nx0Var.Q);
            tL_messages_sendBotRequestedPeer.peer = ep7.n1(nx0Var.b0);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((rr7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(ep7.s1(nx0Var.Q).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(nx0Var.Q).sendRequestTyped(tL_messages_sendBotRequestedPeer, new tc((byte) 0), new aw0(nx0Var, this.e, str, (byte) 1));
        }
        bp3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }
}
