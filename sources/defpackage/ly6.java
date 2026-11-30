package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class ly6 extends ky6 {
    @Override
    public final vz6 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new yz6(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            kr5.i("packageName should be nonempty");
            return null;
        }
        m6d.h("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(vz6 vz6Var) {
    }
}
