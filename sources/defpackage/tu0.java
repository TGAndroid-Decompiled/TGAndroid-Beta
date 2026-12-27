package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class tu0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public tu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ps7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                rx1 rx1Var = (rx1) obj;
                rx1Var.C9 = true;
                rx1Var.A9 = 0;
                rx1Var.Ac = 0;
                rx1Var.g5 = 0;
                rx1Var.Y7();
                rx1Var.Ec(false);
                return;
            case 3:
                ((t42) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((oa2) obj).d.D0();
                return;
            case 6:
                cd2 cd2Var = (cd2) obj;
                cd2Var.R0 = false;
                cd2Var.b = null;
                cd2Var.S0 = false;
                return;
            case 7:
                ((le2) obj).n = null;
                return;
            case 8:
                qt2 qt2Var = (qt2) obj;
                ConnectionsManager.getInstance(qt2Var.d).cancelRequest(qt2Var.r, true);
                qt2Var.q = null;
                qt2Var.r = 0;
                return;
            case 9:
                ((u83) obj).M = false;
                return;
            case 10:
                ((mf5) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((ej6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                return;
            case 14:
                p17 p17Var = (p17) obj;
                p17Var.f = true;
                p17Var.x.set(true);
                return;
            default:
                ((lse) obj).run();
                return;
        }
    }
}
