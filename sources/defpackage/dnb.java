package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dnb extends FrameLayout {
    public TextView a;
    public cnb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        cnb cnbVar = this.b;
        int i = this.d;
        t26 t26Var = (t26) cnbVar;
        t26Var.getClass();
        pdc.h(i).a0 = null;
        pdc.h(i).u(false);
        LaunchActivity launchActivity = t26Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) b00.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(gl.G).withEndAction(new ib5(t26Var, (byte) 22)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new gf2((byte) 0));
    }

    public void setDelegate(cnb cnbVar) {
        this.b = cnbVar;
    }
}
