package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
public final class vb3 extends ojh {
    @Override
    public final Signature[] g(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
