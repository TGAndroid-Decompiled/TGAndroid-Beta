package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class u47 extends q47 {
    @Override
    public final f67 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new j67(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ej6.j("packageName should be nonempty");
            return null;
        }
        i3g.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(f67 f67Var) {
    }
}
