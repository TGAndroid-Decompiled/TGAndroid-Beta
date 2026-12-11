package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class n27 extends m27 {
    @Override
    public final x37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new a47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ih6.i("packageName should be nonempty");
            return null;
        }
        t8d.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(x37 x37Var) {
    }
}
