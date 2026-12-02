package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class h11 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public h11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(ygc.t0).cancelRequest(i, true);
                return;
            default:
                pf6 D0 = pf6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        lf6 lf6Var = (lf6) ((Map.Entry) it.next()).getValue();
                        if (lf6Var.c == i) {
                            ConnectionsManager.getInstance(lf6Var.d).cancelRequest(i, true);
                            it.remove();
                            lf6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
