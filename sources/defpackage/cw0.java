package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class cw0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;

    public cw0(Object obj, int i, byte b) {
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
                ConnectionsManager.getInstance(((gw0) obj).a).cancelRequest(i, true);
                return;
            case 1:
                ((ai1) obj).o0(i);
                return;
            case 2:
                ((ix1) obj).a.getConnectionsManager().cancelRequest(i, true);
                return;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                return;
            case 4:
                jd2 jd2Var = (jd2) obj;
                jd2Var.S0 = false;
                jd2Var.b = null;
                jd2Var.getConnectionsManager().cancelRequest(i, true);
                return;
            case 5:
                ConnectionsManager.getInstance(((p84) ((m84) obj).c.b).J.g1).cancelRequest(i, true);
                return;
            case 6:
                ConnectionsManager.getInstance(((yl5) obj).m1.a).cancelRequest(i, true);
                return;
            case 7:
                ((eq6) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            case 8:
                ((bga) obj).getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ((qbc) obj).k0(i);
                return;
        }
    }
}
