package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class kt0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public kt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rg7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                wu1 wu1Var = (wu1) obj;
                wu1Var.C9 = true;
                wu1Var.A9 = 0;
                wu1Var.Ac = 0;
                wu1Var.g5 = 0;
                wu1Var.Y7();
                wu1Var.Gc(false);
                return;
            case 3:
                ((s12) obj).C0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((i72) obj).d.C0();
                return;
            case 6:
                u92 u92Var = (u92) obj;
                u92Var.R0 = false;
                u92Var.b = null;
                u92Var.S0 = false;
                return;
            case 7:
                ((wa2) obj).n = null;
                return;
            case 8:
                np2 np2Var = (np2) obj;
                ConnectionsManager.getInstance(np2Var.d).cancelRequest(np2Var.r, true);
                np2Var.q = null;
                np2Var.r = 0;
                return;
            case 9:
                ((k43) obj).M = false;
                return;
            case 10:
                ((q85) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((p96) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                return;
            case 14:
                as6 as6Var = (as6) obj;
                as6Var.f = true;
                as6Var.x.set(true);
                return;
            default:
                ((d5g) obj).run();
                return;
        }
    }
}
