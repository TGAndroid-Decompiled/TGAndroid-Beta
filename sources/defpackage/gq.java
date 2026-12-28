package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.window.OnBackInvokedCallback;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class gq implements OnBackInvokedCallback {
    public final byte a;
    public final Object b;

    public gq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onBackInvoked() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nq) obj).t();
                return;
            case 1:
                ((uw4) obj).invoke();
                return;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                Activity activity = photoViewer.H;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).onBackPressed();
                    return;
                } else if (photoViewer.W0()) {
                    photoViewer.A(true, false);
                    return;
                } else {
                    return;
                }
            case 3:
                ((xjb) obj).L();
                return;
            case 4:
                qkb qkbVar = (qkb) obj;
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.onBackPressed();
                    return;
                } else {
                    qkbVar.p();
                    return;
                }
            case 5:
                ((Runnable) obj).run();
                return;
            default:
                ((xgf) obj).run();
                return;
        }
    }
}
