package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class i37 extends h37 {
    @Override
    public final s47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new v47(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ei6.j("packageName should be nonempty");
            return null;
        }
        oad.f("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(s47 s47Var) {
    }
}
