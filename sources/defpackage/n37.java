package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class n37 extends j37 {
    @Override
    public final x47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new b57(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ji6.l("packageName should be nonempty");
            return null;
        }
        i1g.h("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(x47 x47Var) {
    }
}
