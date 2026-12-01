package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class k07 extends j07 {
    @Override
    public final u17 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new x17(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            te6.i("packageName should be nonempty");
            return null;
        }
        u5d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(u17 u17Var) {
    }
}
