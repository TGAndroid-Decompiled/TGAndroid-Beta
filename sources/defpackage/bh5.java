package defpackage;

import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
public final class bh5 implements Runnable {
    public final byte a;
    public final GroupCallMessage b;

    public bh5(GroupCallMessage groupCallMessage, byte b) {
        this.a = b;
        this.b = groupCallMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        GroupCallMessage groupCallMessage = this.b;
        switch (b) {
            case 0:
                GroupCallMessagesController.c(groupCallMessage);
                return;
            default:
                groupCallMessage.notifyStateUpdate();
                return;
        }
    }
}
