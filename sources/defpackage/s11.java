package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class s11 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public s11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(dlc.t0).cancelRequest(i, true);
                return;
            default:
                hi6 D0 = hi6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        di6 di6Var = (di6) ((Map.Entry) it.next()).getValue();
                        if (di6Var.c == i) {
                            ConnectionsManager.getInstance(di6Var.d).cancelRequest(i, true);
                            it.remove();
                            di6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
