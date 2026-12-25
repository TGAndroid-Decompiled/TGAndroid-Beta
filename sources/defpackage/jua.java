package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jua extends e {
    @Override
    public final Context getContext() {
        return cn.X(LaunchActivity.N1);
    }

    @Override
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override
    public final Activity getParentActivity() {
        Activity X = cn.X(a.b);
        if (X == null) {
            return LaunchActivity.N1;
        }
        return X;
    }
}
