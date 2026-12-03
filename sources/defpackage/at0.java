package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class at0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public at0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ej7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                bw1 bw1Var = (bw1) obj;
                bw1Var.v9 = true;
                bw1Var.t9 = 0;
                bw1Var.jc = 0;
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
                vq2 vq2Var = (vq2) obj;
                ConnectionsManager.getInstance(vq2Var.d).cancelRequest(vq2Var.r, true);
                vq2Var.q = null;
                vq2Var.r = 0;
                return;
            case 9:
                ((a63) obj).J = false;
                return;
            case 10:
                ((h75) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((ba6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((gs6) obj).f = true;
                return;
            default:
                ((pzc) obj).run();
                return;
        }
    }
}
