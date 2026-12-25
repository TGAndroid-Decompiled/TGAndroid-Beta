package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueAdsAccountUrl;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
public final class ej implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final FrameLayout d;
    public final Object e;

    public ej(int i, d81 d81Var, h01 h01Var, long j) {
        this.b = i;
        this.d = d81Var;
        this.e = h01Var;
        this.c = j;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
                tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_createConferenceCall, new bi(i, (d81) frameLayout, (h01) obj, this.c));
                return;
            default:
                nm1 nm1Var = (nm1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    d81 d81Var = nm1Var.M0;
                    if (!d81Var.U) {
                        d81Var.setLoading(true);
                        TLMethod_payments_getStarsRevenueAdsAccountUrl tLMethod_payments_getStarsRevenueAdsAccountUrl = new TLMethod_payments_getStarsRevenueAdsAccountUrl();
                        int i2 = this.b;
                        tLMethod_payments_getStarsRevenueAdsAccountUrl.peer = cq7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsRevenueAdsAccountUrl, new ln(nm1Var, activity, (byte) 12));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ej(nm1 nm1Var, int i, long j, Activity activity) {
        this.d = nm1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
