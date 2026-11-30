package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class nz6 extends jz6 {
    @Override
    public final x07 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new b17(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            wd6.i("packageName should be nonempty");
            return null;
        }
        p4d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(x07 x07Var) {
    }
}
