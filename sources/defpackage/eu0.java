package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class eu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public eu0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((iu0) obj).a).cancelRequest(i, true);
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
                ConnectionsManager.getInstance(((r34) ((o34) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((ed5) obj).j1.a).cancelRequest(i, true);
                return;
            case 7:
                ((vg6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((h3a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((vwb) obj).d0(i);
                return;
        }
    }
}
