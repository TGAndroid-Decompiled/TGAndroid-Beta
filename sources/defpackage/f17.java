package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class f17 extends b17 {
    @Override
    public final p27 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new t27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            of6.i("packageName should be nonempty");
            return null;
        }
        h7d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(p27 p27Var) {
    }
}
