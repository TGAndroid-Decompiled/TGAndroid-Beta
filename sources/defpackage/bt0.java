package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class bt0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public bt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fj7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                cw1 cw1Var = (cw1) obj;
                cw1Var.v9 = true;
                cw1Var.t9 = 0;
                cw1Var.jc = 0;
                cw1Var.b5 = 0;
                cw1Var.P7();
                cw1Var.oc(false);
                return;
            case 3:
                ((x22) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((p82) obj).d.D0();
                return;
            case 6:
                va2 va2Var = (va2) obj;
                va2Var.N0 = false;
                va2Var.b = null;
                va2Var.O0 = false;
                return;
            case 7:
                ((dc2) obj).n = null;
                return;
            case 8:
                wq2 wq2Var = (wq2) obj;
                ConnectionsManager.getInstance(wq2Var.d).cancelRequest(wq2Var.r, true);
                wq2Var.q = null;
                wq2Var.r = 0;
                return;
            case 9:
                ((b63) obj).J = false;
                return;
            case 10:
                ((j75) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((da6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((is6) obj).f = true;
                return;
            default:
                ((qzc) obj).run();
                return;
        }
    }
}
