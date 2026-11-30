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
                ((ig7) obj).run();
                return;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                return;
            case 2:
                cv1 cv1Var = (cv1) obj;
                cv1Var.u9 = true;
                cv1Var.s9 = 0;
                cv1Var.gc = 0;
                cv1Var.b5 = 0;
                cv1Var.P7();
                cv1Var.oc(false);
                return;
            case 3:
                s12 s12Var = (s12) obj;
                hsa hsaVar = s12Var.m4;
                if (hsaVar != null) {
                    hsaVar.d();
                }
                hsa hsaVar2 = new hsa((Object) s12Var.b, (rl4) hsa.p, 0.0f);
                s12Var.m4 = hsaVar2;
                hsaVar2.m.a(1.5f);
                s12Var.m4.m.b(1500.0f);
                s12Var.m4.h();
                return;
            case 4:
                ((View) obj).setTag(null);
                return;
            case 5:
                m92 m92Var = (m92) obj;
                m92Var.N0 = false;
                m92Var.b = null;
                m92Var.O0 = false;
                return;
            case 6:
                ((ua2) obj).n = null;
                return;
            case 7:
                op2 op2Var = (op2) obj;
                ConnectionsManager.getInstance(op2Var.d).cancelRequest(op2Var.r, true);
                op2Var.q = null;
                op2Var.r = 0;
                return;
            case 8:
                ((k43) obj).J = false;
                return;
            case 9:
                ((m45) obj).c("AUTH_CANCELED");
                return;
            case 10:
                ((h76) obj).b();
                return;
            case 11:
                ((CancellationTokenSource) obj).cancel();
                return;
            case 12:
                ((np6) obj).f = true;
                return;
            default:
                ((ryc) obj).run();
                return;
        }
    }
}
