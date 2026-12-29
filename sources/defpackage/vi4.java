package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class vi4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public vi4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((dj4) viewGroup).y = null;
                u91 u91Var = (u91) view;
                u91Var.animate().cancel();
                u91Var.animate().alpha(0.0f).setDuration(150L).setListener(new ui4(this, (byte) 0));
                return;
            default:
                ((jc6) viewGroup).s = null;
                u91 u91Var2 = (u91) view;
                u91Var2.animate().cancel();
                u91Var2.animate().alpha(0.0f).setDuration(150L).setListener(new ui4(this, (byte) 22));
                return;
        }
    }
}
