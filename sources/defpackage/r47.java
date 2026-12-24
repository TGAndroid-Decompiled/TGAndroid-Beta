package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class r47 extends q47 {
    @Override
    public final a67 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new d67(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            vi6.i("packageName should be nonempty");
            return null;
        }
        hed.f("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(a67 a67Var) {
    }
}
