package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ji implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final FrameLayout d;
    public final Object e;

    public ji(int i, c61 c61Var, my0 my0Var, long j) {
        this.b = i;
        this.d = c61Var;
        this.e = my0Var;
        this.c = j;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
                createconferencecall.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(createconferencecall, new gh(i, (c61) frameLayout, (my0) obj, this.c));
                return;
            default:
                jk1 jk1Var = (jk1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    c61 c61Var = jk1Var.J0;
                    if (!c61Var.R) {
                        c61Var.setLoading(true);
                        TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                        int i2 = this.b;
                        tL_payments_getStarsRevenueAdsAccountUrl.peer = ye7.t1(i2).k1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new qm(jk1Var, activity, (byte) 12));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ji(jk1 jk1Var, int i, long j, Activity activity) {
        this.d = jk1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
