package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class b21 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public b21(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(b6f.w0).cancelRequest(i, true);
                return;
            default:
                ki6 D0 = ki6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        gi6 gi6Var = (gi6) ((Map.Entry) it.next()).getValue();
                        if (gi6Var.c == i) {
                            ConnectionsManager.getInstance(gi6Var.d).cancelRequest(i, true);
                            it.remove();
                            gi6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
