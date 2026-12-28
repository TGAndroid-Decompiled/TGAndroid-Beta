package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
public final class cw0 implements bp7, tm3 {
    public final hx0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final ex0 e;

    public cw0(hx0 hx0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, ex0 ex0Var) {
        this.a = hx0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = ex0Var;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            t2e t2eVar = new t2e();
            hx0 hx0Var = this.a;
            gj7.w1(hx0Var.Q);
            t2eVar.peer = gj7.q1(hx0Var.b0);
            String str = this.c;
            t2eVar.webapp_req_id = str;
            t2eVar.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t2eVar.requested_peers.add(gj7.w1(hx0Var.Q).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(hx0Var.Q).sendRequestTyped(t2eVar, new lc((byte) 0), new uv0(hx0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            t2e t2eVar = new t2e();
            hx0 hx0Var = this.a;
            gj7.w1(hx0Var.Q);
            t2eVar.peer = gj7.q1(hx0Var.b0);
            String str = this.c;
            t2eVar.webapp_req_id = str;
            t2eVar.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((wl7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                t2eVar.requested_peers.add(gj7.w1(hx0Var.Q).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(hx0Var.Q).sendRequestTyped(t2eVar, new lc((byte) 0), new uv0(hx0Var, this.e, str, (byte) 1));
        }
        zm3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }
}
