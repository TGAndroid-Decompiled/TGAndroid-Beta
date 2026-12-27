package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class ja7 extends ia7 {
    @Override
    public final tb7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new wb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            po6.j("packageName should be nonempty");
            return null;
        }
        yaf.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(tb7 tb7Var) {
    }
}
