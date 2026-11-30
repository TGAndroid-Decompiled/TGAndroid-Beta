package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gt0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public gt0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((kt0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((xe1) obj).g0(i);
                return;
            case 2:
                ((mu1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                int i2 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                n92 n92Var = (n92) obj;
                n92Var.O0 = false;
                n92Var.b = null;
                n92Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((a24) ((x14) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((lb5) obj).n1.a).cancelRequest(i, true);
                return;
            case 7:
                ((df6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((o1a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((vub) obj).c0(i);
                return;
        }
    }
}
