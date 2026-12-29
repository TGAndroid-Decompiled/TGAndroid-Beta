package defpackage;

import android.widget.FrameLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jie extends FrameLayout {
    public od6 a;
    public iie b;
    public icd c;
    public ScrollView d;
    public int e;

    public final void a() {
        iie iieVar = this.b;
        int i = this.e;
        be3 be3Var = (be3) iieVar;
        be3Var.getClass();
        t9f.h(i).d0 = null;
        t9f.h(i).u(false);
        LaunchActivity launchActivity = (LaunchActivity) be3Var.b;
        ArrayList arrayList = launchActivity.h0;
        if (!arrayList.isEmpty()) {
            ((e) h50.g(1, arrayList)).onResume();
        }
        launchActivity.E0.animate().alpha(0.0f).setDuration(150L).setInterpolator(nm.G).withEndAction(new yy5(be3Var, (byte) 8)).start();
        ?? tLMethod = new TLMethod();
        tLMethod.id = this.c.id;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new bg1((byte) 2));
    }

    public void setDelegate(iie iieVar) {
        this.b = iieVar;
    }
}
