package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
public final class cw0 implements gq7, um3 {
    public final hx0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final fx0 e;

    public cw0(hx0 hx0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, fx0 fx0Var) {
        this.a = hx0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = fx0Var;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            q5e q5eVar = new q5e();
            hx0 hx0Var = this.a;
            mk7.w1(hx0Var.Q);
            q5eVar.peer = mk7.q1(hx0Var.b0);
            String str = this.c;
            q5eVar.webapp_req_id = str;
            q5eVar.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q5eVar.requested_peers.add(mk7.w1(hx0Var.Q).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(hx0Var.Q).sendRequestTyped(q5eVar, new lc((byte) 0), new uv0(hx0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            q5e q5eVar = new q5e();
            hx0 hx0Var = this.a;
            mk7.w1(hx0Var.Q);
            q5eVar.peer = mk7.q1(hx0Var.b0);
            String str = this.c;
            q5eVar.webapp_req_id = str;
            q5eVar.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((bn7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                q5eVar.requested_peers.add(mk7.w1(hx0Var.Q).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(hx0Var.Q).sendRequestTyped(q5eVar, new lc((byte) 0), new uv0(hx0Var, this.e, str, (byte) 1));
        }
        an3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }
}
