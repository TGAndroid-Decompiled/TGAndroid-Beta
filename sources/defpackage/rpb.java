package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rpb extends FrameLayout {
    public TextView a;
    public qpb b;
    public TLRPC.TL_help_termsOfService c;
    public int d;

    public final void a() {
        qpb qpbVar = this.b;
        int i = this.d;
        u46 u46Var = (u46) qpbVar;
        u46Var.getClass();
        bgc.h(i).a0 = null;
        bgc.h(i).u(false);
        LaunchActivity launchActivity = u46Var.a;
        ArrayList arrayList = launchActivity.e0;
        if (!arrayList.isEmpty()) {
            ((e) m00.g(1, arrayList)).onResume();
        }
        launchActivity.B0.animate().alpha(0.0f).setDuration(150L).setInterpolator(gl.G).withEndAction(new kc5(u46Var, (byte) 25)).start();
        TLRPC.TL_help_acceptTermsOfService tL_help_acceptTermsOfService = new TLRPC.TL_help_acceptTermsOfService();
        tL_help_acceptTermsOfService.id = this.c.id;
        ConnectionsManager.getInstance(this.d).sendRequest(tL_help_acceptTermsOfService, new ag2((byte) 0));
    }

    public void setDelegate(qpb qpbVar) {
        this.b = qpbVar;
    }
}
