package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class ka7 extends ga7 {
    @Override
    public final ub7 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new yb7(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            po6.j("packageName should be nonempty");
            return null;
        }
        yaf.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(ub7 ub7Var) {
    }
}
