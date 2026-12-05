package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class q17 extends m17 {
    @Override
    public final a37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new e37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            zf6.i("packageName should be nonempty");
            return null;
        }
        b8d.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(a37 a37Var) {
    }
}
