package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
public final class cx0 implements fw7, tp3 {
    public final hy0 a;
    public final boolean[] b;
    public final String c;
    public final TL_keyboard.TL_buttonTypeRequestPeer d;
    public final ey0 e;

    public cx0(hy0 hy0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, ey0 ey0Var) {
        this.a = hy0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = ey0Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            vad vadVar = new vad();
            hy0 hy0Var = this.a;
            kq7.w1(hy0Var.Q);
            vadVar.peer = kq7.r1(hy0Var.b0);
            String str = this.c;
            vadVar.webapp_req_id = str;
            vadVar.button_id = this.d.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vadVar.requested_peers.add(kq7.w1(hy0Var.Q).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(hy0Var.Q).sendRequestTyped(vadVar, new oc((byte) 0), new uw0(hy0Var, this.e, str, (byte) 2));
        }
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            vad vadVar = new vad();
            hy0 hy0Var = this.a;
            kq7.w1(hy0Var.Q);
            vadVar.peer = kq7.r1(hy0Var.b0);
            String str = this.c;
            vadVar.webapp_req_id = str;
            vadVar.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((zs7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                vadVar.requested_peers.add(kq7.w1(hy0Var.Q).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(hy0Var.Q).sendRequestTyped(vadVar, new oc((byte) 0), new uw0(hy0Var, this.e, str, (byte) 1));
        }
        zp3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }
}
