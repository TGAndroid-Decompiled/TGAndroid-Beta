package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class ht0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public ht0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((um7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                zv1 zv1Var = (zv1) obj;
                zv1Var.x9 = true;
                zv1Var.v9 = 0;
                zv1Var.uc = 0;
                zv1Var.c5 = 0;
                zv1Var.N7();
                zv1Var.rc(false);
                return;
            case 3:
                ((u22) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((q82) obj).d.D0();
                return;
            case 6:
                eb2 eb2Var = (eb2) obj;
                eb2Var.O0 = false;
                eb2Var.b = null;
                eb2Var.P0 = false;
                return;
            case 7:
                ((oc2) obj).n = null;
                return;
            case 8:
                or2 or2Var = (or2) obj;
                ConnectionsManager.getInstance(or2Var.d).cancelRequest(or2Var.r, true);
                or2Var.q = null;
                or2Var.r = 0;
                return;
            case 9:
                ((r63) obj).J = false;
                return;
            case 10:
                ((da5) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((jd6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((sv6) obj).f = true;
                return;
            default:
                ((c5d) obj).run();
                return;
        }
    }
}
