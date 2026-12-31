package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class mu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public mu0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((qu0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((yf1) obj).o0(i);
                return;
            case 2:
                ((iu1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                u92 u92Var = (u92) obj;
                u92Var.S0 = false;
                u92Var.b = null;
                u92Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((z24) ((i6) ((uw1) obj).d).b).J.g1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((rd5) obj).m1.a).cancelRequest(i, true);
                return;
            case 7:
                ((vg6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((t1a) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 9:
                ((uxe) obj).k0(i);
                return;
            default:
                zif zifVar = (zif) obj;
                zifVar.p = false;
                ConnectionsManager.getInstance(zifVar.b).cancelRequest(i, true);
                return;
        }
    }
}
