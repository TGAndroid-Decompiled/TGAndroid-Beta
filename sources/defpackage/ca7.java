package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class ca7 extends ba7 {
    @Override
    public final mb7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new pb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            to6.k("packageName should be nonempty");
            return null;
        }
        pod.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(mb7 mb7Var) {
    }
}
