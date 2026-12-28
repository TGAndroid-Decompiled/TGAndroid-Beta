package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
public final class cl0 {
    public final Context a;

    public cl0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final PackageInfo a(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }
}
