package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_messages_sendBotRequestedPeer;
public final class hx0 implements jw7, aq3 {
    public final my0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final jy0 e;

    public hx0(my0 my0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, jy0 jy0Var) {
        this.a = my0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = jy0Var;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            my0 my0Var = this.a;
            pq7.v1(my0Var.Q);
            tLMethod_messages_sendBotRequestedPeer.peer = pq7.q1(my0Var.b0);
            String str = this.c;
            tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
            tLMethod_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(pq7.v1(my0Var.Q).m1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(my0Var.Q).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new oc((byte) 0), new zw0(my0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            my0 my0Var = this.a;
            pq7.v1(my0Var.Q);
            tLMethod_messages_sendBotRequestedPeer.peer = pq7.q1(my0Var.b0);
            String str = this.c;
            tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
            tLMethod_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((dt7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(pq7.v1(my0Var.Q).m1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(my0Var.Q).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new oc((byte) 0), new zw0(my0Var, this.e, str, (byte) 1));
        }
        gq3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }
}
