package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ah implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ah(int i, int[] iArr, pc6 pc6Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = pc6Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        int[] iArr;
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                xo1 xo1Var = (xo1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (xo1Var != null) {
                    xo1Var.run();
                    return;
                }
                return;
            case 1:
                pc6 pc6Var = (pc6) obj;
                String str = LaunchActivity.J1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (pc6Var != null) {
                    pc6Var.run();
                    return;
                }
                return;
            default:
                ((pq7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                return;
        }
    }

    public ah(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
