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
                ((xe1) obj).f0(i);
                return;
            case 2:
                ((mu1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                int i2 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                m92 m92Var = (m92) obj;
                m92Var.O0 = false;
                m92Var.b = null;
                m92Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((x14) ((u14) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((ha5) obj).n1.a).cancelRequest(i, true);
                return;
            case 7:
                ((yd6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((h0a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((ntb) obj).b0(i);
                return;
        }
    }
}
