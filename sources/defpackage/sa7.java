package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class sa7 extends oa7 {
    @Override
    public final cc7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new gc7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            wo6.j("packageName should be nonempty");
            return null;
        }
        uod.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(cc7 cc7Var) {
    }
}
