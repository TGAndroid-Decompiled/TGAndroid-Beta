package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class vt0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public vt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ll7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                yv1 yv1Var = (yv1) obj;
                yv1Var.C9 = true;
                yv1Var.A9 = 0;
                yv1Var.Ac = 0;
                yv1Var.g5 = 0;
                yv1Var.Y7();
                yv1Var.Ec(false);
                return;
            case 3:
                ((v22) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((o82) obj).d.D0();
                return;
            case 6:
                ab2 ab2Var = (ab2) obj;
                ab2Var.R0 = false;
                ab2Var.b = null;
                ab2Var.S0 = false;
                return;
            case 7:
                ((dc2) obj).n = null;
                return;
            case 8:
                br2 br2Var = (br2) obj;
                ConnectionsManager.getInstance(br2Var.d).cancelRequest(br2Var.r, true);
                br2Var.q = null;
                br2Var.r = 0;
                return;
            case 9:
                ((y53) obj).M = false;
                return;
            case 10:
                ((ib5) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((zc6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                return;
            case 14:
                ru6 ru6Var = (ru6) obj;
                ru6Var.f = true;
                ru6Var.x.set(true);
                return;
            default:
                ((qkf) obj).run();
                return;
        }
    }
}
