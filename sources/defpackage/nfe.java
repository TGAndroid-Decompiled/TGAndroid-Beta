package defpackage;

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nfe extends FrameLayout {
    public kd6 a;
    public mfe b;
    public o9d c;
    public ScrollView d;
    public int e;

    public final void a() {
        mfe mfeVar = this.b;
        int i = this.e;
        ae3 ae3Var = (ae3) mfeVar;
        ae3Var.getClass();
        b6f.h(i).d0 = null;
        b6f.h(i).u(false);
        LaunchActivity launchActivity = (LaunchActivity) ae3Var.b;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) h50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(nm.G).withEndAction(new xy5(ae3Var, (byte) 8)).start();
        ?? tLMethod = new TLMethod();
        tLMethod.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new ag1((byte) 2));
    }

    public void setDelegate(mfe mfeVar) {
        this.b = mfeVar;
    }
}
