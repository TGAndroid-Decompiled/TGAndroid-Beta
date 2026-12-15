package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class o37 extends n37 {
    @Override
    public final y47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new b57(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ji6.j("packageName should be nonempty");
            return null;
        }
        bbd.f("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(y47 y47Var) {
    }
}
