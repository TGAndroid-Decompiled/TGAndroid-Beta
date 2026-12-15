package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class j37 extends f37 {
    @Override
    public final t47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new x47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ei6.j("packageName should be nonempty");
            return null;
        }
        oad.f("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(t47 t47Var) {
    }
}
