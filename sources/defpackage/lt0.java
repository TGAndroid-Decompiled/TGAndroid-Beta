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
                ((pk7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                hw1 hw1Var = (hw1) obj;
                hw1Var.v9 = true;
                hw1Var.t9 = 0;
                hw1Var.sc = 0;
                hw1Var.b5 = 0;
                hw1Var.Q7();
                hw1Var.rc(false);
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
                cb2 cb2Var = (cb2) obj;
                cb2Var.N0 = false;
                cb2Var.b = null;
                cb2Var.O0 = false;
                return;
            case 7:
                ((kc2) obj).n = null;
                return;
            case 8:
                er2 er2Var = (er2) obj;
                ConnectionsManager.getInstance(er2Var.d).cancelRequest(er2Var.r, true);
                er2Var.q = null;
                er2Var.r = 0;
                return;
            case 9:
                ((i63) obj).J = false;
                return;
            case 10:
                ((b95) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((wb6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((rt6) obj).f = true;
                return;
            default:
                ((xvc) obj).run();
                return;
        }
    }
}
