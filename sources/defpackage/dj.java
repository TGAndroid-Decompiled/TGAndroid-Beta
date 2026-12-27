package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class dj implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final FrameLayout d;
    public final Object e;

    public dj(int i, z71 z71Var, d01 d01Var, long j) {
        this.b = i;
        this.d = z71Var;
        this.e = d01Var;
        this.c = j;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ai(i, (z71) frameLayout, (d01) obj, this.c));
                return;
            default:
                jm1 jm1Var = (jm1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    z71 z71Var = jm1Var.M0;
                    if (!z71Var.U) {
                        z71Var.setLoading(true);
                        ?? tLMethod2 = new TLMethod();
                        int i2 = this.b;
                        tLMethod2.peer = kq7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new jn(jm1Var, activity, (byte) 12));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dj(jm1 jm1Var, int i, long j, Activity activity) {
        this.d = jm1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
