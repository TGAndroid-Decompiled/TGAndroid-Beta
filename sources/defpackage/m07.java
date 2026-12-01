package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class m07 extends i07 {
    @Override
    public final w17 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new a27(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            ue6.j("packageName should be nonempty");
            return null;
        }
        s5d.j("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(w17 w17Var) {
    }
}
