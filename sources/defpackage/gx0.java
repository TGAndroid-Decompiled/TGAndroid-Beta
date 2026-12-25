package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_messages_sendBotRequestedPeer;
public final class gx0 implements vv7, yp3 {
    public final ly0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final iy0 e;

    public gx0(ly0 ly0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, iy0 iy0Var) {
        this.a = ly0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = iy0Var;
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
            ly0 ly0Var = this.a;
            cq7.w1(ly0Var.Q);
            tLMethod_messages_sendBotRequestedPeer.peer = cq7.r1(ly0Var.b0);
            String str = this.c;
            tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
            tLMethod_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(cq7.w1(ly0Var.Q).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(ly0Var.Q).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new oc((byte) 0), new yw0(ly0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            ly0 ly0Var = this.a;
            cq7.w1(ly0Var.Q);
            tLMethod_messages_sendBotRequestedPeer.peer = cq7.r1(ly0Var.b0);
            String str = this.c;
            tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
            tLMethod_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((ps7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(cq7.w1(ly0Var.Q).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(ly0Var.Q).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new oc((byte) 0), new yw0(ly0Var, this.e, str, (byte) 1));
        }
        eq3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }
}
