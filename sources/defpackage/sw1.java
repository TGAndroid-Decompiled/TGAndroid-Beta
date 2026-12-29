package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sw1 implements gq7, um3 {
    public final ChatActivityEnterView a;
    public final dc7 b;
    public final TL_keyboard.TL_buttonTypeRequestPeer c;

    public sw1(ChatActivityEnterView chatActivityEnterView, dc7 dc7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = dc7Var;
        this.c = tL_buttonTypeRequestPeer;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            q5e q5eVar = new q5e();
            ChatActivityEnterView chatActivityEnterView = this.a;
            mk7 w1 = mk7.w1(chatActivityEnterView.U);
            dc7 dc7Var = this.b;
            q5eVar.peer = w1.p1(dc7Var.k.peer_id);
            q5eVar.flags |= 1;
            q5eVar.msg_id = dc7Var.j1();
            q5eVar.button_id = this.c.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q5eVar.requested_peers.add(mk7.w1(chatActivityEnterView.U).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(q5eVar, null);
        }
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            q5e q5eVar = new q5e();
            ChatActivityEnterView chatActivityEnterView = this.a;
            mk7 w1 = mk7.w1(chatActivityEnterView.U);
            dc7 dc7Var = this.b;
            q5eVar.peer = w1.p1(dc7Var.k.peer_id);
            q5eVar.flags |= 1;
            q5eVar.msg_id = dc7Var.j1();
            q5eVar.button_id = this.c.button_id;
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
                q5eVar.requested_peers.add(mk7.w1(chatActivityEnterView.U).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(q5eVar, null);
        }
        an3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }
}
