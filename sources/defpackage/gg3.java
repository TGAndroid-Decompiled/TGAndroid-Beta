package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
public final class gg3 extends sr5 {
    @Override
    public final Signature[] h(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
