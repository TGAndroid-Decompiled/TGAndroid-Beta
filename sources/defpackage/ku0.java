package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ku0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public ku0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((ou0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((cg1) obj).h0(i);
                return;
            case 2:
                ((qv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                int i2 = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                za2 za2Var = (za2) obj;
                za2Var.O0 = false;
                za2Var.b = null;
                za2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((w34) ((t34) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((td5) obj).j1.a).cancelRequest(i, true);
                return;
            case 7:
                ((lh6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((z4a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((syb) obj).d0(i);
                return;
        }
    }
}
