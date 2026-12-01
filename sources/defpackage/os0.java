package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class os0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public os0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mi7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                ov1 ov1Var = (ov1) obj;
                ov1Var.v9 = true;
                ov1Var.t9 = 0;
                ov1Var.jc = 0;
                ov1Var.b5 = 0;
                ov1Var.O7();
                ov1Var.nc(false);
                return;
            case 3:
                ((j22) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((b82) obj).d.D0();
                return;
            case 6:
                ha2 ha2Var = (ha2) obj;
                ha2Var.N0 = false;
                ha2Var.b = null;
                ha2Var.O0 = false;
                return;
            case 7:
                ((pb2) obj).n = null;
                return;
            case 8:
                iq2 iq2Var = (iq2) obj;
                ConnectionsManager.getInstance(iq2Var.d).cancelRequest(iq2Var.r, true);
                iq2Var.q = null;
                iq2Var.r = 0;
                return;
            case 9:
                ((h53) obj).J = false;
                return;
            case 10:
                ((o65) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((i96) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((or6) obj).f = true;
                return;
            default:
                ((xzc) obj).run();
                return;
        }
    }
}
