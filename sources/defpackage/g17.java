package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class g17 extends c17 {
    @Override
    public final q27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new u27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            pf6.i("packageName should be nonempty");
            return null;
        }
        h7d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(q27 q27Var) {
    }
}
