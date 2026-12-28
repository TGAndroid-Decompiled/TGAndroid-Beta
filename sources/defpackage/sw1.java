package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sw1 implements bp7, tm3 {
    public final ChatActivityEnterView a;
    public final xa7 b;
    public final TL_keyboard.TL_buttonTypeRequestPeer c;

    public sw1(ChatActivityEnterView chatActivityEnterView, xa7 xa7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = xa7Var;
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
            t2e t2eVar = new t2e();
            ChatActivityEnterView chatActivityEnterView = this.a;
            gj7 w1 = gj7.w1(chatActivityEnterView.U);
            xa7 xa7Var = this.b;
            t2eVar.peer = w1.p1(xa7Var.k.peer_id);
            t2eVar.flags |= 1;
            t2eVar.msg_id = xa7Var.j1();
            t2eVar.button_id = this.c.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t2eVar.requested_peers.add(gj7.w1(chatActivityEnterView.U).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(t2eVar, null);
        }
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            t2e t2eVar = new t2e();
            ChatActivityEnterView chatActivityEnterView = this.a;
            gj7 w1 = gj7.w1(chatActivityEnterView.U);
            xa7 xa7Var = this.b;
            t2eVar.peer = w1.p1(xa7Var.k.peer_id);
            t2eVar.flags |= 1;
            t2eVar.msg_id = xa7Var.j1();
            t2eVar.button_id = this.c.button_id;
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
                t2eVar.requested_peers.add(gj7.w1(chatActivityEnterView.U).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(t2eVar, null);
        }
        zm3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }
}
