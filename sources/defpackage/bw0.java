package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class bw0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public bw0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((fw0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((yh1) obj).o0(i);
                return;
            case 2:
                ((gx1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                id2 id2Var = (id2) obj;
                id2Var.S0 = false;
                id2Var.b = null;
                id2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((n84) ((k84) obj).c.b).J.g1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((ul5) obj).m1.a).cancelRequest(i, true);
                return;
            case 7:
                ((bq6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((bfa) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 9:
                ((hac) obj).k0(i);
                return;
            default:
                dwc dwcVar = (dwc) obj;
                dwcVar.p = false;
                ConnectionsManager.getInstance(dwcVar.b).cancelRequest(i, true);
                return;
        }
    }
}
