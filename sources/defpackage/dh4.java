package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class dh4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public dh4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
        this.a = b;
        this.e = viewGroup;
        this.c = view;
        this.b = frameLayout;
        this.d = onPreDrawListener;
    }

    @Override
    public final void onDismiss() {
        byte b = this.a;
        View view = this.c;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                ((lh4) viewGroup).y = null;
                z81 z81Var = (z81) view;
                z81Var.animate().cancel();
                z81Var.animate().alpha(0.0f).setDuration(150L).setListener(new ei2(this, (byte) 26));
                return;
            default:
                ((r96) viewGroup).s = null;
                z81 z81Var2 = (z81) view;
                z81Var2.animate().cancel();
                z81Var2.animate().alpha(0.0f).setDuration(150L).setListener(new sw4(this, (byte) 16));
                return;
        }
    }
}
