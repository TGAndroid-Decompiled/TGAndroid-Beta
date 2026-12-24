package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_messages_sendBotRequestedPeer;
public final class qv0 implements fq7, im3 {
    public final vw0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final sw0 e;

    public qv0(vw0 vw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, sw0 sw0Var) {
        this.a = vw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = sw0Var;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            vw0 vw0Var = this.a;
            pk7.u1(vw0Var.N);
            tLMethod_messages_sendBotRequestedPeer.peer = pk7.p1(vw0Var.V);
            String str = this.c;
            tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
            tLMethod_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(pk7.u1(vw0Var.N).l1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(vw0Var.N).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new tc((byte) 0), new iv0(vw0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            vw0 vw0Var = this.a;
            pk7.u1(vw0Var.N);
            tLMethod_messages_sendBotRequestedPeer.peer = pk7.p1(vw0Var.V);
            String str = this.c;
            tLMethod_messages_sendBotRequestedPeer.webapp_req_id = str;
            tLMethod_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((dn7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(pk7.u1(vw0Var.N).l1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(vw0Var.N).sendRequestTyped(tLMethod_messages_sendBotRequestedPeer, new tc((byte) 0), new iv0(vw0Var, this.e, str, (byte) 1));
        }
        om3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }
}
