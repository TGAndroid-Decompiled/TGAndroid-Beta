package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class cf4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public cf4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((kf4) viewGroup).y = null;
                b81 b81Var = (b81) view;
                b81Var.animate().cancel();
                b81Var.animate().alpha(0.0f).setDuration(150L).setListener(new mn2(this, (byte) 20));
                return;
            default:
                ((p76) viewGroup).s = null;
                b81 b81Var2 = (b81) view;
                b81Var2.animate().cancel();
                b81Var2.animate().alpha(0.0f).setDuration(150L).setListener(new cf5(this, (byte) 10));
                return;
        }
    }
}
