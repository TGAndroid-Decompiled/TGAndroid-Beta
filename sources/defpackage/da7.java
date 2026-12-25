package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class da7 extends z97 {
    @Override
    public final nb7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new rb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            to6.k("packageName should be nonempty");
            return null;
        }
        pod.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(nb7 nb7Var) {
    }
}
