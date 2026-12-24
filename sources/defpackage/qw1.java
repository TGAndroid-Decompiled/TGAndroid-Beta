package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_messages_sendBotRequestedPeer;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qw1 implements fq7, im3 {
    public final ChatActivityEnterView a;
    public final fc7 b;
    public final TL_keyboard.TL_buttonTypeRequestPeer c;

    public qw1(ChatActivityEnterView chatActivityEnterView, fc7 fc7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = fc7Var;
        this.c = tL_buttonTypeRequestPeer;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        int i = ChatActivityEnterView.V7;
        if (!arrayList.isEmpty()) {
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            ChatActivityEnterView chatActivityEnterView = this.a;
            pk7 u1 = pk7.u1(chatActivityEnterView.R);
            fc7 fc7Var = this.b;
            tLMethod_messages_sendBotRequestedPeer.peer = u1.o1(fc7Var.k.peer_id);
            tLMethod_messages_sendBotRequestedPeer.flags |= 1;
            tLMethod_messages_sendBotRequestedPeer.msg_id = fc7Var.i1();
            tLMethod_messages_sendBotRequestedPeer.button_id = this.c.button_id;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(pk7.u1(chatActivityEnterView.R).l1(((Long) obj).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tLMethod_messages_sendBotRequestedPeer, null);
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        int i3 = ChatActivityEnterView.V7;
        if (!arrayList.isEmpty()) {
            TLMethod_messages_sendBotRequestedPeer tLMethod_messages_sendBotRequestedPeer = new TLMethod_messages_sendBotRequestedPeer();
            ChatActivityEnterView chatActivityEnterView = this.a;
            pk7 u1 = pk7.u1(chatActivityEnterView.R);
            fc7 fc7Var = this.b;
            tLMethod_messages_sendBotRequestedPeer.peer = u1.o1(fc7Var.k.peer_id);
            tLMethod_messages_sendBotRequestedPeer.flags |= 1;
            tLMethod_messages_sendBotRequestedPeer.msg_id = fc7Var.i1();
            tLMethod_messages_sendBotRequestedPeer.button_id = this.c.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                hashSet.add(Long.valueOf(((dn7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tLMethod_messages_sendBotRequestedPeer.requested_peers.add(pk7.u1(chatActivityEnterView.R).l1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tLMethod_messages_sendBotRequestedPeer, null);
        }
        om3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }
}
