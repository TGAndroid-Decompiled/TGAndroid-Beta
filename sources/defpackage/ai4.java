package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class ai4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public ai4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((ii4) viewGroup).y = null;
                n91 n91Var = (n91) view;
                n91Var.animate().cancel();
                n91Var.animate().alpha(0.0f).setDuration(150L).setListener(new zi2(this, (byte) 26));
                return;
            default:
                ((cc6) viewGroup).s = null;
                n91 n91Var2 = (n91) view;
                n91Var2.animate().cancel();
                n91Var2.animate().alpha(0.0f).setDuration(150L).setListener(new sx4(this, (byte) 19));
                return;
        }
    }
}
