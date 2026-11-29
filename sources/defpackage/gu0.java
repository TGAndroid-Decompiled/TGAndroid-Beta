package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public gu0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((ku0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((vf1) obj).h0(i);
                return;
            case 2:
                ((jv1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                int i2 = ChatActivityEnterView.f8;
                ((ChatActivityEnterView) obj).E3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                ja2 ja2Var = (ja2) obj;
                ja2Var.O0 = false;
                ja2Var.b = null;
                ja2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((t24) ((q24) obj).c.b).G.d1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((db5) obj).n1.a).cancelRequest(i, true);
                return;
            case 7:
                ((te6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((p0a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((aub) obj).d0(i);
                return;
        }
    }
}
