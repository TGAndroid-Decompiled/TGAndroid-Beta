package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class j31 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public j31(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(hwc.w0).cancelRequest(i, true);
                return;
            default:
                xo6 D0 = xo6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        to6 to6Var = (to6) ((Map.Entry) it.next()).getValue();
                        if (to6Var.c == i) {
                            ConnectionsManager.getInstance(to6Var.d).cancelRequest(i, true);
                            it.remove();
                            to6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
