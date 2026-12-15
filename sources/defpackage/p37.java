package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class p37 extends l37 {
    @Override
    public final z47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new d57(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ji6.j("packageName should be nonempty");
            return null;
        }
        bbd.f("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(z47 z47Var) {
    }
}
