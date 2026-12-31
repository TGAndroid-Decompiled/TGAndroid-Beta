package defpackage;

import android.content.DialogInterface;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
public final class r11 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;

    public r11(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(zhf.w0).cancelRequest(i, true);
                return;
            default:
                rf6 D0 = rf6.D0();
                if (i != 0) {
                    Iterator it = D0.T.entrySet().iterator();
                    while (it.hasNext()) {
                        nf6 nf6Var = (nf6) ((Map.Entry) it.next()).getValue();
                        if (nf6Var.c == i) {
                            ConnectionsManager.getInstance(nf6Var.d).cancelRequest(i, true);
                            it.remove();
                            nf6Var.a();
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
