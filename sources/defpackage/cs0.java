package defpackage;

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;
public final class cs0 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final Object b;

    public cs0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lh7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                cv1 cv1Var = (cv1) obj;
                cv1Var.v9 = true;
                cv1Var.t9 = 0;
                cv1Var.jc = 0;
                cv1Var.b5 = 0;
                cv1Var.O7();
                cv1Var.oc(false);
                return;
            case 3:
                s12 s12Var = (s12) obj;
                pta ptaVar = s12Var.m4;
                if (ptaVar != null) {
                    ptaVar.d();
                }
                pta ptaVar2 = new pta((Object) s12Var.b, (wl4) pta.p, 0.0f);
                s12Var.m4 = ptaVar2;
                ptaVar2.m.a(1.5f);
                s12Var.m4.m.b(1500.0f);
                s12Var.m4.h();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                n92 n92Var = (n92) obj;
                n92Var.N0 = false;
                n92Var.b = null;
                n92Var.O0 = false;
                return;
            case 6:
                ((va2) obj).n = null;
                return;
            case 7:
                pp2 pp2Var = (pp2) obj;
                ConnectionsManager.getInstance(pp2Var.d).cancelRequest(pp2Var.r, true);
                pp2Var.q = null;
                pp2Var.r = 0;
                return;
            case 8:
                ((m43) obj).J = false;
                return;
            case 9:
                ((q55) obj).c("AUTH_CANCELED");
                return;
            case 10:
                ((k86) obj).b();
                return;
            case 11:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 12:
                ((qq6) obj).f = true;
                return;
            default:
                ((uyc) obj).run();
                return;
        }
    }
}
