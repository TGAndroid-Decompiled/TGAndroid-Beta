package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class m37 extends i37 {
    @Override
    public final w47 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new a57(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            gi6.j("packageName should be nonempty");
            return null;
        }
        xad.f("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(w47 w47Var) {
    }
}
