package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tta extends e {
    @Override
    public final Context getContext() {
        return cm.X(LaunchActivity.L1);
    }

    @Override
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override
    public final Activity getParentActivity() {
        Activity X = cm.X(a.b);
        if (X == null) {
            return LaunchActivity.L1;
        }
        return X;
    }
}
