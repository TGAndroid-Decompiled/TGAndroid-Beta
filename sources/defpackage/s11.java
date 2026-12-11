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
                ConnectionsManager.getInstance(djc.t0).cancelRequest(i, true);
                return;
            default:
                jh6 D0 = jh6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        fh6 fh6Var = (fh6) ((Map.Entry) it.next()).getValue();
                        if (fh6Var.c == i) {
                            ConnectionsManager.getInstance(fh6Var.d).cancelRequest(i, true);
                            it.remove();
                            fh6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
