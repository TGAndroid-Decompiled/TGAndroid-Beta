package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class l37 extends k37 {
    @Override
    public final v47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new y47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            gi6.j("packageName should be nonempty");
            return null;
        }
        xad.f("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(v47 v47Var) {
    }
}
