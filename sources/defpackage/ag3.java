package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;
public final class ag3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public ag3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cg3 cg3Var = (cg3) obj;
                Dialog dialog = cg3Var.w0;
                if (dialog != null) {
                    cg3Var.onDismiss(dialog);
                    return;
                }
                return;
            default:
                ImageView imageView = ((PhotoViewer) obj).E3;
                if (imageView != null) {
                    imageView.animate().alpha(0.0f).withEndAction(new h58(this, (byte) 12)).setDuration(150L).start();
                    return;
                }
                return;
        }
    }
}
