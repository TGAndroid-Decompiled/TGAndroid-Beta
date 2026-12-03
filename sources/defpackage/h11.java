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
                ConnectionsManager.getInstance(xgc.t0).cancelRequest(i, true);
                return;
            default:
                of6 D0 = of6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        kf6 kf6Var = (kf6) ((Map.Entry) it.next()).getValue();
                        if (kf6Var.c == i) {
                            ConnectionsManager.getInstance(kf6Var.d).cancelRequest(i, true);
                            it.remove();
                            kf6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
