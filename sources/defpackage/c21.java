package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class c21 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public c21(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(t9f.w0).cancelRequest(i, true);
                return;
            default:
                fj6 D0 = fj6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        bj6 bj6Var = (bj6) ((Map.Entry) it.next()).getValue();
                        if (bj6Var.c == i) {
                            ConnectionsManager.getInstance(bj6Var.d).cancelRequest(i, true);
                            it.remove();
                            bj6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
