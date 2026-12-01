package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class l07 extends h07 {
    @Override
    public final v17 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new z17(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            te6.i("packageName should be nonempty");
            return null;
        }
        u5d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(v17 v17Var) {
    }
}
