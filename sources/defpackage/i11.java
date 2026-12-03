package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class i11 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public i11(int i, byte b) {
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
                qf6 D0 = qf6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        mf6 mf6Var = (mf6) ((Map.Entry) it.next()).getValue();
                        if (mf6Var.c == i) {
                            ConnectionsManager.getInstance(mf6Var.d).cancelRequest(i, true);
                            it.remove();
                            mf6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
