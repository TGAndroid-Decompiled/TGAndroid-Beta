package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class t47 extends s47 {
    @Override
    public final e67 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new h67(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ej6.j("packageName should be nonempty");
            return null;
        }
        i3g.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(e67 e67Var) {
    }
}
