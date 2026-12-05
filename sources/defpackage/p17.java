package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class p17 extends o17 {
    @Override
    public final z27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new c37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            zf6.i("packageName should be nonempty");
            return null;
        }
        b8d.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(z27 z27Var) {
    }
}
