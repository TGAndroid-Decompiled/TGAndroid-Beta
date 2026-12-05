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
                ((qj7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                bw1 bw1Var = (bw1) obj;
                bw1Var.v9 = true;
                bw1Var.t9 = 0;
                bw1Var.oc = 0;
                bw1Var.b5 = 0;
                bw1Var.P7();
                bw1Var.pc(false);
                return;
            case 3:
                ((w22) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((o82) obj).d.D0();
                return;
            case 6:
                ua2 ua2Var = (ua2) obj;
                ua2Var.N0 = false;
                ua2Var.b = null;
                ua2Var.O0 = false;
                return;
            case 7:
                ((cc2) obj).n = null;
                return;
            case 8:
                wq2 wq2Var = (wq2) obj;
                ConnectionsManager.getInstance(wq2Var.d).cancelRequest(wq2Var.r, true);
                wq2Var.q = null;
                wq2Var.r = 0;
                return;
            case 9:
                ((a63) obj).J = false;
                return;
            case 10:
                ((r75) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((na6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((ss6) obj).f = true;
                return;
            default:
                ((ixc) obj).run();
                return;
        }
    }
}
