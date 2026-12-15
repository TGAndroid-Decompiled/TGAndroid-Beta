package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLRPC;
public abstract class ig5 extends jg9 implements GroupCallMessagesController.CallMessageListener {
    public List c;
    public boolean d;
    public int e;
    public TLRPC.InputGroupCall f;

    @Override
    public final int b() {
        List list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(0, groupCallMessage);
        i(0);
    }

    @Override
    public final void onPopGroupCallMessage() {
        List list = this.c;
        if (list != null && !list.isEmpty()) {
            int size = this.c.size() - 1;
            this.c.remove(size);
            s(size);
        }
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        gg5 gg5Var = (gg5) fh9Var;
        List list = this.c;
        if (list != null && list.size() > i) {
            ((hg5) gg5Var.a).set((GroupCallMessage) this.c.get(i));
        }
    }
}
