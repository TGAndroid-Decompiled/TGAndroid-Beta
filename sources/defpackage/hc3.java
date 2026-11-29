package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
public final class hc3 extends dee {
    @Override
    public final Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
