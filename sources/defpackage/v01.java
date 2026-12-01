package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class v01 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public v01(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(yfc.t0).cancelRequest(i, true);
                return;
            default:
                ue6 D0 = ue6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        qe6 qe6Var = (qe6) ((Map.Entry) it.next()).getValue();
                        if (qe6Var.c == i) {
                            ConnectionsManager.getInstance(qe6Var.d).cancelRequest(i, true);
                            it.remove();
                            qe6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
