package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class a37 extends w27 {
    @Override
    public final k47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new o47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            jh6.j("packageName should be nonempty");
            return null;
        }
        c9d.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(k47 k47Var) {
    }
}
