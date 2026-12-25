package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_messages_sendBotRequestedPeer;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ry1 implements vv7, yp3 {
    public final ChatActivityEnterView a;
    public final qh7 b;
    public final TL_keyboard.TL_buttonTypeRequestPeer c;

    public ry1(ChatActivityEnterView chatActivityEnterView, qh7 qh7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = qh7Var;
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
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            ChatActivityEnterView chatActivityEnterView = this.a;
            cq7 w1 = cq7.w1(chatActivityEnterView.U);
            qh7 qh7Var = this.b;
            tLMethod_messages_sendBotRequestedPeer.peer = w1.q1(qh7Var.k.peer_id);
            tLMethod_messages_sendBotRequestedPeer.flags |= 1;
            tLMethod_messages_sendBotRequestedPeer.msg_id = qh7Var.i1();
            tLMethod_messages_sendBotRequestedPeer.button_id = this.c.button_id;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(cq7.w1(chatActivityEnterView.U).n1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(tLMethod_messages_sendBotRequestedPeer, null);
        }
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            ChatActivityEnterView chatActivityEnterView = this.a;
            cq7 w1 = cq7.w1(chatActivityEnterView.U);
            qh7 qh7Var = this.b;
            tLMethod_messages_sendBotRequestedPeer.peer = w1.q1(qh7Var.k.peer_id);
            tLMethod_messages_sendBotRequestedPeer.flags |= 1;
            tLMethod_messages_sendBotRequestedPeer.msg_id = qh7Var.i1();
            tLMethod_messages_sendBotRequestedPeer.button_id = this.c.button_id;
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
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(cq7.w1(chatActivityEnterView.U).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(tLMethod_messages_sendBotRequestedPeer, null);
        }
        eq3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }
}
