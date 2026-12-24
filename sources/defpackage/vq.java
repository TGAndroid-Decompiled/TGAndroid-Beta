package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.window.OnBackInvokedCallback;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class vq implements OnBackInvokedCallback {
    public final byte a;
    public final Object b;

    public vq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onBackInvoked() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cr) obj).s();
                return;
            case 1:
                ((a15) obj).invoke();
                return;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                Activity activity = photoViewer.H;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).onBackPressed();
                    return;
                } else if (photoViewer.W0()) {
                    photoViewer.C(true, false);
                    return;
                } else {
                    return;
                }
            case 3:
                ((svb) obj).L();
                return;
            case 4:
                lwb lwbVar = (lwb) obj;
                LaunchActivity launchActivity = LaunchActivity.O1;
                if (launchActivity != null) {
                    launchActivity.onBackPressed();
                    return;
                } else {
                    lwbVar.p();
                    return;
                }
            case 5:
                ((Runnable) obj).run();
                return;
            default:
                ((c7d) obj).run();
                return;
        }
    }
}
