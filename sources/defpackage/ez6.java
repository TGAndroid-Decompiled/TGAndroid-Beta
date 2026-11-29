package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class ez6 extends dz6 {
    @Override
    public final o07 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new r07(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            no5.i("packageName should be nonempty");
            return null;
        }
        w3d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(o07 o07Var) {
    }
}
