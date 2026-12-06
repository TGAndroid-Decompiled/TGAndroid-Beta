package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gsb extends FrameLayout {
    public TextView a;
    public fsb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        fsb fsbVar = this.b;
        int i = this.d;
        d66 d66Var = (d66) fsbVar;
        d66Var.getClass();
        uic.h(i).a0 = null;
        uic.h(i).u(false);
        LaunchActivity launchActivity = d66Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) f10.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(ul.G).withEndAction(new dd5(d66Var, (byte) 27)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new sg2((byte) 0));
    }

    public void setDelegate(fsb fsbVar) {
        this.b = fsbVar;
    }
}
