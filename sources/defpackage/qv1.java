package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qv1 implements am7, dl3 {
    public final ChatActivityEnterView a;
    public final z77 b;
    public final TL_keyboard.TL_buttonTypeRequestPeer c;

    public qv1(ChatActivityEnterView chatActivityEnterView, z77 z77Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = z77Var;
        this.c = tL_buttonTypeRequestPeer;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            ree reeVar = new ree();
            ChatActivityEnterView chatActivityEnterView = this.a;
            gg7 w1 = gg7.w1(chatActivityEnterView.U);
            z77 z77Var = this.b;
            reeVar.peer = w1.p1(z77Var.k.peer_id);
            reeVar.flags |= 1;
            reeVar.msg_id = z77Var.j1();
            reeVar.button_id = this.c.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                reeVar.requested_peers.add(gg7.w1(chatActivityEnterView.U).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(reeVar, null);
        }
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            ree reeVar = new ree();
            ChatActivityEnterView chatActivityEnterView = this.a;
            gg7 w1 = gg7.w1(chatActivityEnterView.U);
            z77 z77Var = this.b;
            reeVar.peer = w1.p1(z77Var.k.peer_id);
            reeVar.flags |= 1;
            reeVar.msg_id = z77Var.j1();
            reeVar.button_id = this.c.button_id;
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
                reeVar.requested_peers.add(gg7.w1(chatActivityEnterView.U).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(reeVar, null);
        }
        jl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }
}
