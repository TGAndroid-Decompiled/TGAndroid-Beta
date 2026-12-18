package defpackage;

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v2c extends FrameLayout {
    public mi6 a;
    public u2c b;
    public TLRPC.TL_help_termsOfService c;
    public ScrollView d;
    public int e;

    public final void a() {
        u2c u2cVar = this.b;
        int i = this.e;
        od6 od6Var = (od6) u2cVar;
        od6Var.getClass();
        ztc.h(i).d0 = null;
        ztc.h(i).u(false);
        LaunchActivity launchActivity = od6Var.a;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) y40.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(cm.G).withEndAction(new nd6(od6Var, (byte) 0)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(tL_help_acceptTermsOfService, new hi2((byte) 0));
    }

    public void setDelegate(u2c u2cVar) {
        this.b = u2cVar;
    }
}
