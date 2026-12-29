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
                ((qm7) obj).run();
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
                yv1Var.Gc(false);
                return;
            case 3:
                ((w22) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((p82) obj).d.D0();
                return;
            case 6:
                bb2 bb2Var = (bb2) obj;
                bb2Var.R0 = false;
                bb2Var.b = null;
                bb2Var.S0 = false;
                return;
            case 7:
                ((ec2) obj).n = null;
                return;
            case 8:
                cr2 cr2Var = (cr2) obj;
                ConnectionsManager.getInstance(cr2Var.d).cancelRequest(cr2Var.r, true);
                cr2Var.q = null;
                cr2Var.r = 0;
                return;
            case 9:
                ((z53) obj).M = false;
                return;
            case 10:
                ((kb5) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((dd6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                return;
            case 14:
                xv6 xv6Var = (xv6) obj;
                xv6Var.f = true;
                xv6Var.x.set(true);
                return;
            default:
                ((jxf) obj).run();
                return;
        }
    }
}
