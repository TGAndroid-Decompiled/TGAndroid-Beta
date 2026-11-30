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
                ConnectionsManager.getInstance(wec.t0).cancelRequest(i, true);
                return;
            default:
                xd6 D0 = xd6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        td6 td6Var = (td6) ((Map.Entry) it.next()).getValue();
                        if (td6Var.c == i) {
                            ConnectionsManager.getInstance(td6Var.d).cancelRequest(i, true);
                            it.remove();
                            td6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
