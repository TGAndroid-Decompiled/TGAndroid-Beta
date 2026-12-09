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
                ((cl7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                kw1 kw1Var = (kw1) obj;
                kw1Var.v9 = true;
                kw1Var.t9 = 0;
                kw1Var.oc = 0;
                kw1Var.b5 = 0;
                kw1Var.P7();
                kw1Var.qc(false);
                return;
            case 3:
                ((f32) obj).D0();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                ((x82) obj).d.D0();
                return;
            case 6:
                eb2 eb2Var = (eb2) obj;
                eb2Var.N0 = false;
                eb2Var.b = null;
                eb2Var.O0 = false;
                return;
            case 7:
                ((mc2) obj).n = null;
                return;
            case 8:
                fr2 fr2Var = (fr2) obj;
                ConnectionsManager.getInstance(fr2Var.d).cancelRequest(fr2Var.r, true);
                fr2Var.q = null;
                fr2Var.r = 0;
                return;
            case 9:
                ((k63) obj).J = false;
                return;
            case 10:
                ((c95) obj).c("AUTH_CANCELED");
                return;
            case 11:
                ((xb6) obj).b();
                return;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 13:
                ((du6) obj).f = true;
                return;
            default:
                ((gwc) obj).run();
                return;
        }
    }
}
