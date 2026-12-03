package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mqb extends FrameLayout {
    public TextView a;
    public lqb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        lqb lqbVar = this.b;
        int i = this.d;
        p56 p56Var = (p56) lqbVar;
        p56Var.getClass();
        ygc.h(i).a0 = null;
        ygc.h(i).u(false);
        LaunchActivity launchActivity = p56Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) a10.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(pl.G).withEndAction(new sc5(p56Var, (byte) 26)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new og2((byte) 0));
    }

    public void setDelegate(lqb lqbVar) {
        this.b = lqbVar;
    }
}
