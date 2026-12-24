package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;
public final class d8 implements Runnable {
    public final byte a;
    public final ActionBarOverlayLayout b;

    public d8(ActionBarOverlayLayout actionBarOverlayLayout, byte b) {
        this.a = b;
        this.b = actionBarOverlayLayout;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ActionBarOverlayLayout actionBarOverlayLayout = this.b;
        switch (b) {
            case 0:
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.Q = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.R);
                return;
            default:
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.Q = actionBarOverlayLayout.d.animate().translationY(-actionBarOverlayLayout.d.getHeight()).setListener(actionBarOverlayLayout.R);
                return;
        }
    }
}
