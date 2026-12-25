package defpackage;

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_acceptTermsOfService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q3c extends FrameLayout {
    public tj6 a;
    public p3c b;
    public TLRPC.TL_help_termsOfService c;
    public ScrollView d;
    public int e;

    public final void a() {
        p3c p3cVar = this.b;
        int i = this.e;
        te6 te6Var = (te6) p3cVar;
        te6Var.getClass();
        yuc.h(i).d0 = null;
        yuc.h(i).u(false);
        LaunchActivity launchActivity = te6Var.a;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) y50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(cn.G).withEndAction(new q46(te6Var, (byte) 8)).start();
        TLMethod_help_acceptTermsOfService tLMethod_help_acceptTermsOfService = new TLMethod_help_acceptTermsOfService();
        tLMethod_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_help_acceptTermsOfService, new jj2((byte) 0));
    }

    public void setDelegate(p3c p3cVar) {
        this.b = p3cVar;
    }
}
