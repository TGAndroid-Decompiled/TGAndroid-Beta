package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class f17 extends e17 {
    @Override
    public final p27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new s27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            pf6.i("packageName should be nonempty");
            return null;
        }
        h7d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(p27 p27Var) {
    }
}
