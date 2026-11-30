package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class k01 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public k01(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(pdc.t0).cancelRequest(i, true);
                return;
            default:
                sc6 D0 = sc6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        pc6 pc6Var = (pc6) ((Map.Entry) it.next()).getValue();
                        if (pc6Var.c == i) {
                            ConnectionsManager.getInstance(pc6Var.d).cancelRequest(i, true);
                            it.remove();
                            pc6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
