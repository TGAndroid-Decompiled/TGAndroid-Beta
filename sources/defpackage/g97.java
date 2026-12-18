package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class g97 extends c97 {
    @Override
    public final pa7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new ta7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            nn6.k("packageName should be nonempty");
            return null;
        }
        ild.c("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(pa7 pa7Var) {
    }
}
