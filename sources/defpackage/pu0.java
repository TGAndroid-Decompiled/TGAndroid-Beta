package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class pu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public pu0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((tu0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((eg1) obj).i0(i);
                return;
            case 2:
                ((rv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                int i2 = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                cb2 cb2Var = (cb2) obj;
                cb2Var.O0 = false;
                cb2Var.b = null;
                cb2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((y34) ((v34) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((xe5) obj).j1.a).cancelRequest(i, true);
                return;
            case 7:
                ((pi6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((l5a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((hzb) obj).e0(i);
                return;
        }
    }
}
