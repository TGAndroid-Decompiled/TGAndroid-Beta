package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class d31 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public d31(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(mfe.w0).cancelRequest(i, true);
                return;
            default:
                qo6 D0 = qo6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        mo6 mo6Var = (mo6) ((Map.Entry) it.next()).getValue();
                        if (mo6Var.c == i) {
                            ConnectionsManager.getInstance(mo6Var.d).cancelRequest(i, true);
                            it.remove();
                            mo6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
