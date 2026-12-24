package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public lu0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((pu0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((fg1) obj).h0(i);
                return;
            case 2:
                ((jv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                int i2 = ChatActivityEnterView.V7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                eb2 eb2Var = (eb2) obj;
                eb2Var.P0 = false;
                eb2Var.b = null;
                eb2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((n44) ((k44) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((jg5) obj).j1.a).cancelRequest(i, true);
                return;
            case 7:
                ((ck6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((q8a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((t3c) obj).d0(i);
                return;
        }
    }
}
