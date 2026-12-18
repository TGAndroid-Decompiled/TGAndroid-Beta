package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sx1 implements yu7, vo3 {
    public final ChatActivityEnterView a;
    public final ug7 b;
    public final TL_keyboard.TL_buttonTypeRequestPeer c;

    public sx1(ChatActivityEnterView chatActivityEnterView, ug7 ug7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = ug7Var;
        this.c = tL_buttonTypeRequestPeer;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        float f = ChatActivityEnterView.j9;
        if (!arrayList.isEmpty()) {
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            ChatActivityEnterView chatActivityEnterView = this.a;
            ep7 s1 = ep7.s1(chatActivityEnterView.U);
            ug7 ug7Var = this.b;
            tL_messages_sendBotRequestedPeer.peer = s1.m1(ug7Var.k.peer_id);
            tL_messages_sendBotRequestedPeer.flags |= 1;
            tL_messages_sendBotRequestedPeer.msg_id = ug7Var.f1();
            tL_messages_sendBotRequestedPeer.button_id = this.c.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tL_messages_sendBotRequestedPeer.requested_peers.add(ep7.s1(chatActivityEnterView.U).j1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(tL_messages_sendBotRequestedPeer, null);
        }
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        float f = ChatActivityEnterView.j9;
        if (!arrayList.isEmpty()) {
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            ChatActivityEnterView chatActivityEnterView = this.a;
            ep7 s1 = ep7.s1(chatActivityEnterView.U);
            ug7 ug7Var = this.b;
            tL_messages_sendBotRequestedPeer.peer = s1.m1(ug7Var.k.peer_id);
            tL_messages_sendBotRequestedPeer.flags |= 1;
            tL_messages_sendBotRequestedPeer.msg_id = ug7Var.f1();
            tL_messages_sendBotRequestedPeer.button_id = this.c.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((rr7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(ep7.s1(chatActivityEnterView.U).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(tL_messages_sendBotRequestedPeer, null);
        }
        bp3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }
}
