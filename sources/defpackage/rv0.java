package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
public final class rv0 implements am7, dl3 {
    public final ww0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final uw0 e;

    public rv0(ww0 ww0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, uw0 uw0Var) {
        this.a = ww0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = uw0Var;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            ree reeVar = new ree();
            ww0 ww0Var = this.a;
            gg7.w1(ww0Var.Q);
            reeVar.peer = gg7.q1(ww0Var.b0);
            String str = this.c;
            reeVar.webapp_req_id = str;
            reeVar.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                reeVar.requested_peers.add(gg7.w1(ww0Var.Q).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(ww0Var.Q).sendRequestTyped(reeVar, new mc((byte) 0), new jv0(ww0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            ree reeVar = new ree();
            ww0 ww0Var = this.a;
            gg7.w1(ww0Var.Q);
            reeVar.peer = gg7.q1(ww0Var.b0);
            String str = this.c;
            reeVar.webapp_req_id = str;
            reeVar.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((vi7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                reeVar.requested_peers.add(gg7.w1(ww0Var.Q).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(ww0Var.Q).sendRequestTyped(reeVar, new mc((byte) 0), new jv0(ww0Var, this.e, str, (byte) 1));
        }
        jl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }
}
