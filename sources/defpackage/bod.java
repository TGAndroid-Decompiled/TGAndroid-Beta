package defpackage;

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bod extends FrameLayout {
    public pj6 a;
    public aod b;
    public TLRPC.TL_help_termsOfService c;
    public ScrollView d;
    public int e;

    public final void a() {
        aod aodVar = this.b;
        int i = this.e;
        oe6 oe6Var = (oe6) aodVar;
        oe6Var.getClass();
        mfe.h(i).d0 = null;
        mfe.h(i).u(false);
        LaunchActivity launchActivity = oe6Var.a;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) w50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(an.G).withEndAction(new m46(oe6Var, (byte) 6)).start();
        ?? tLMethod = new TLMethod();
        tLMethod.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new cj2((byte) 0));
    }

    public void setDelegate(aod aodVar) {
        this.b = aodVar;
    }
}
