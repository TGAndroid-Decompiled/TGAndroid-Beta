package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class lt0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public lt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pl7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.v9 = true;
                gw1Var.t9 = 0;
                gw1Var.rc = 0;
                gw1Var.b5 = 0;
                gw1Var.M7();
                gw1Var.oc(false);
                return;
            case 3:
                ((b32) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((v82) obj).d.D0();
                return;
            case 6:
                fb2 fb2Var = (fb2) obj;
                fb2Var.N0 = false;
                fb2Var.b = null;
                fb2Var.O0 = false;
                return;
            case 7:
                ((pc2) obj).n = null;
                return;
            case 8:
                qr2 qr2Var = (qr2) obj;
                ConnectionsManager.getInstance(qr2Var.d).cancelRequest(qr2Var.r, true);
                qr2Var.q = null;
                qr2Var.r = 0;
                return;
            case 9:
                ((w63) obj).J = false;
                return;
            case 10:
                ((u95) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((uc6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((ou6) obj).f = true;
                return;
            default:
                ((xxc) obj).run();
                return;
        }
    }
}
