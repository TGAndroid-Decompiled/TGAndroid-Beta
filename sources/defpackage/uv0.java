package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public final class uv0 implements bo7, ul3 {
    public final zw0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final ww0 e;

    public uv0(zw0 zw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, ww0 ww0Var) {
        this.a = zw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = ww0Var;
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
            zw0 zw0Var = this.a;
            li7.s1(zw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = li7.n1(zw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tL_messages_sendBotRequestedPeer.requested_peers.add(li7.s1(zw0Var.N).j1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(zw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new sc((byte) 0), new mv0(zw0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            zw0 zw0Var = this.a;
            li7.s1(zw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = li7.n1(zw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((yk7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(li7.s1(zw0Var.N).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(zw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new sc((byte) 0), new mv0(zw0Var, this.e, str, (byte) 1));
        }
        am3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }
}
