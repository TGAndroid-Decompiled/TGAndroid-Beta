package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class ui4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public ui4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((cj4) viewGroup).y = null;
                t91 t91Var = (t91) view;
                t91Var.animate().cancel();
                t91Var.animate().alpha(0.0f).setDuration(150L).setListener(new ti4(this, (byte) 0));
                return;
            default:
                ((fc6) viewGroup).s = null;
                t91 t91Var2 = (t91) view;
                t91Var2.animate().cancel();
                t91Var2.animate().alpha(0.0f).setDuration(150L).setListener(new ti4(this, (byte) 22));
                return;
        }
    }
}
