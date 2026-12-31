package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;
public final class kh3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public kh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nh3 nh3Var = (nh3) obj;
                Dialog dialog = nh3Var.z0;
                if (dialog != null) {
                    nh3Var.onDismiss(dialog);
                    return;
                }
                return;
            default:
                ImageView imageView = ((PhotoViewer) obj).H3;
                if (imageView != null) {
                    imageView.animate().alpha(0.0f).withEndAction(new ke8(this, (byte) 4)).setDuration(150L).start();
                    return;
                }
                return;
        }
    }
}
