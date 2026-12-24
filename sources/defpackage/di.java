package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueAdsAccountUrl;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
public final class di implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final FrameLayout d;
    public final Object e;

    public di(int i, l61 l61Var, ry0 ry0Var, long j) {
        this.b = i;
        this.d = l61Var;
        this.e = ry0Var;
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
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_createConferenceCall, new ah(i, (l61) frameLayout, (ry0) obj, this.c));
                return;
            default:
                sk1 sk1Var = (sk1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    l61 l61Var = sk1Var.J0;
                    if (!l61Var.R) {
                        l61Var.setLoading(true);
                        TLMethod_payments_getStarsRevenueAdsAccountUrl tLMethod_payments_getStarsRevenueAdsAccountUrl = new TLMethod_payments_getStarsRevenueAdsAccountUrl();
                        int i2 = this.b;
                        tLMethod_payments_getStarsRevenueAdsAccountUrl.peer = pk7.u1(i2).l1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsRevenueAdsAccountUrl, new km(sk1Var, activity, (byte) 12));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public di(sk1 sk1Var, int i, long j, Activity activity) {
        this.d = sk1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
