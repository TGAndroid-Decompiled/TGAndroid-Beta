package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class m37 extends l37 {
    @Override
    public final w47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new z47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            hi6.j("packageName should be nonempty");
            return null;
        }
        zad.f("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(w47 w47Var) {
    }
}
