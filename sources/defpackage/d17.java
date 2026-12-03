package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class d17 extends c17 {
    @Override
    public final n27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new q27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            nf6.i("packageName should be nonempty");
            return null;
        }
        g7d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(n27 n27Var) {
    }
}
