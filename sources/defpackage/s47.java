package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class s47 extends o47 {
    @Override
    public final b67 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new f67(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            vi6.i("packageName should be nonempty");
            return null;
        }
        hed.e("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(b67 b67Var) {
    }
}
