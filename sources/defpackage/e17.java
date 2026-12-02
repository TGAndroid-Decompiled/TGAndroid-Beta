package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class e17 extends d17 {
    @Override
    public final o27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new r27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            of6.i("packageName should be nonempty");
            return null;
        }
        h7d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(o27 o27Var) {
    }
}
