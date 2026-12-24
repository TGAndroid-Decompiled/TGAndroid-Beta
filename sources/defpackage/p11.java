package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class p11 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public p11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(znc.t0).cancelRequest(i, true);
                return;
            default:
                wi6 D0 = wi6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        si6 si6Var = (si6) ((Map.Entry) it.next()).getValue();
                        if (si6Var.c == i) {
                            ConnectionsManager.getInstance(si6Var.d).cancelRequest(i, true);
                            it.remove();
                            si6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
