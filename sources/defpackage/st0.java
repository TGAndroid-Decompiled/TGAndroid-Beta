package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class st0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public st0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((wt0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((jf1) obj).g0(i);
                return;
            case 2:
                ((yu1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                int i2 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                ha2 ha2Var = (ha2) obj;
                ha2Var.O0 = false;
                ha2Var.b = null;
                ha2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((x24) ((u24) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((jc5) obj).j1.a).cancelRequest(i, true);
                return;
            case 7:
                ((bg6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((q2a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((awb) obj).c0(i);
                return;
        }
    }
}
