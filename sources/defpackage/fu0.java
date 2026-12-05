package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public fu0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(((ju0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((wf1) obj).h0(i);
                return;
            case 2:
                ((lv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                int i2 = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                ua2 ua2Var = (ua2) obj;
                ua2Var.O0 = false;
                ua2Var.b = null;
                ua2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((s34) ((p34) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((nd5) obj).j1.a).cancelRequest(i, true);
                return;
            case 7:
                ((gh6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((p4a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((lyb) obj).d0(i);
                return;
        }
    }
}
