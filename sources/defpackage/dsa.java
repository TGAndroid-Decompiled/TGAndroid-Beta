package defpackage;

import android.telephony.SubscriptionManager;
import org.telegram.messenger.Utilities;
public final class dsa extends SubscriptionManager.OnSubscriptionsChangedListener {
    public boolean a;

    @Override
    public final void onSubscriptionsChanged() {
        if (this.a) {
            this.a = false;
        } else {
            Utilities.d.b(new cl6((byte) 29));
        }
    }
}
