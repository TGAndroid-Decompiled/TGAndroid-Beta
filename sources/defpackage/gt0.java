package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class gt0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public gt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wj7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.v9 = true;
                gw1Var.t9 = 0;
                gw1Var.oc = 0;
                gw1Var.b5 = 0;
                gw1Var.P7();
                gw1Var.qc(false);
                return;
            case 3:
                ((b32) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((t82) obj).d.D0();
                return;
            case 6:
                za2 za2Var = (za2) obj;
                za2Var.N0 = false;
                za2Var.b = null;
                za2Var.O0 = false;
                return;
            case 7:
                ((hc2) obj).n = null;
                return;
            case 8:
                ar2 ar2Var = (ar2) obj;
                ConnectionsManager.getInstance(ar2Var.d).cancelRequest(ar2Var.r, true);
                ar2Var.q = null;
                ar2Var.r = 0;
                return;
            case 9:
                ((e63) obj).J = false;
                return;
            case 10:
                ((x75) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((sa6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((ys6) obj).f = true;
                return;
            default:
                ((pxc) obj).run();
                return;
        }
    }
}
