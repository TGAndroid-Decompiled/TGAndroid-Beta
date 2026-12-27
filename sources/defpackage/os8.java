package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;
public final class os8 extends AnimatorListenerAdapter {
    public final byte a;
    public final View b;
    public final PhotoViewer c;

    public os8(PhotoViewer photoViewer, View view, byte b) {
        this.a = b;
        this.c = photoViewer;
        this.b = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.b;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 0:
                photoViewer.E3 = false;
                photoViewer.l4.run();
                an.i3(new wi8(this, view, (byte) 12), 100L);
                return;
            default:
                photoViewer.E3 = false;
                view.setOutlineProvider(null);
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                tt8 tt8Var = photoViewer.I2;
                if (tt8Var != null) {
                    tt8Var.setOutlineProvider(null);
                }
                SurfaceView surfaceView = photoViewer.G2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                    return;
                }
                return;
        }
    }
}
