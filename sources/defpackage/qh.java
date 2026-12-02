package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class qh implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final FrameLayout d;
    public final Object e;

    public qh(int i, a61 a61Var, ky0 ky0Var, long j) {
        this.b = i;
        this.d = a61Var;
        this.e = ky0Var;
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
                ConnectionsManager.getInstance(i).sendRequest(createconferencecall, new ng(i, (a61) frameLayout, (ky0) obj, this.c));
                return;
            default:
                jk1 jk1Var = (jk1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    a61 a61Var = jk1Var.J0;
                    if (!a61Var.R) {
                        a61Var.setLoading(true);
                        TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                        int i2 = this.b;
                        tL_payments_getStarsRevenueAdsAccountUrl.peer = zg7.s1(i2).j1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new xl(jk1Var, activity, (byte) 12));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public qh(jk1 jk1Var, int i, long j, Activity activity) {
        this.d = jk1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
