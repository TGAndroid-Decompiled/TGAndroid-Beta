package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class j11 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public j11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(aec.t0).cancelRequest(i, true);
                return;
            default:
                nd6 D0 = nd6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        kd6 kd6Var = (kd6) ((Map.Entry) it.next()).getValue();
                        if (kd6Var.c == i) {
                            ConnectionsManager.getInstance(kd6Var.d).cancelRequest(i, true);
                            it.remove();
                            kd6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
