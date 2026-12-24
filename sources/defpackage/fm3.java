package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;
public final class fm3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public fm3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hm3 hm3Var = (hm3) obj;
                Dialog dialog = hm3Var.z0;
                if (dialog != null) {
                    hm3Var.onDismiss(dialog);
                    return;
                }
                return;
            default:
                ImageView imageView = ((PhotoViewer) obj).H3;
                if (imageView != null) {
                    imageView.animate().alpha(0.0f).withEndAction(new aq8(this, (byte) 3)).setDuration(150L).start();
                    return;
                }
                return;
        }
    }
}
