package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
public final class pd3 extends gpe {
    @Override
    public final Signature[] k(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
