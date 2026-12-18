package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class f97 extends e97 {
    @Override
    public final oa7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new ra7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            nn6.k("packageName should be nonempty");
            return null;
        }
        ild.c("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(oa7 oa7Var) {
    }
}
