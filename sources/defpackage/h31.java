package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class h31 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public h31(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(yuc.w0).cancelRequest(i, true);
                return;
            default:
                uo6 D0 = uo6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        qo6 qo6Var = (qo6) ((Map.Entry) it.next()).getValue();
                        if (qo6Var.c == i) {
                            ConnectionsManager.getInstance(qo6Var.d).cancelRequest(i, true);
                            it.remove();
                            qo6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
