package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class v17 extends u17 {
    @Override
    public final f37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new i37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            eg6.i("packageName should be nonempty");
            return null;
        }
        i8d.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void d(f37 f37Var) {
    }
}
