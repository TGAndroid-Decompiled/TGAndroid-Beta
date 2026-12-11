package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
public final class hd3 extends rje {
    @Override
    public final Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
