package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class mz6 extends lz6 {
    @Override
    public final w07 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new z07(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            wd6.i("packageName should be nonempty");
            return null;
        }
        p4d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(w07 w07Var) {
    }
}
