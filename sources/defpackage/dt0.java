package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class dt0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public dt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((eh7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                zv1 zv1Var = (zv1) obj;
                zv1Var.u9 = true;
                zv1Var.s9 = 0;
                zv1Var.ic = 0;
                zv1Var.b5 = 0;
                zv1Var.Q7();
                zv1Var.qc(false);
                return;
            case 3:
                o22 o22Var = (o22) obj;
                qsa qsaVar = o22Var.m4;
                if (qsaVar != null) {
                    qsaVar.d();
                }
                qsa qsaVar2 = new qsa((Object) o22Var.b, (zl4) qsa.p, 0.0f);
                o22Var.m4 = qsaVar2;
                qsaVar2.m.a(1.5f);
                o22Var.m4.m.b(1500.0f);
                o22Var.m4.h();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ja2 ja2Var = (ja2) obj;
                ja2Var.N0 = false;
                ja2Var.b = null;
                ja2Var.O0 = false;
                return;
            case 6:
                ((rb2) obj).n = null;
                return;
            case 7:
                lq2 lq2Var = (lq2) obj;
                ConnectionsManager.getInstance(lq2Var.d).cancelRequest(lq2Var.r, true);
                lq2Var.q = null;
                lq2Var.r = 0;
                return;
            case 8:
                ((i53) obj).J = false;
                return;
            case 9:
                ((i55) obj).c("AUTH_CANCELED");
                return;
            case 10:
                ((c86) obj).b();
                return;
            case 11:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 12:
                ((hq6) obj).f = true;
                return;
            default:
                ((hzc) obj).run();
                return;
        }
    }
}
