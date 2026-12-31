package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class v07 extends u07 {
    @Override
    public final h27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new k27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            qf6.j("packageName should be nonempty");
            return null;
        }
        scg.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(h27 h27Var) {
    }
}
