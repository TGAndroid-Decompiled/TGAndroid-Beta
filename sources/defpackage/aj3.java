package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;
public final class aj3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public aj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cj3 cj3Var = (cj3) obj;
                Dialog dialog = cj3Var.z0;
                if (dialog != null) {
                    cj3Var.onDismiss(dialog);
                    return;
                }
                return;
            default:
                ImageView imageView = ((PhotoViewer) obj).H3;
                if (imageView != null) {
                    imageView.animate().alpha(0.0f).withEndAction(new hh8(this, (byte) 5)).setDuration(150L).start();
                    return;
                }
                return;
        }
    }
}
