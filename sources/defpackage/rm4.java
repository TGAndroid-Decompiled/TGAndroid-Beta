package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class rm4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public rm4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((zm4) viewGroup).y = null;
                cb1 cb1Var = (cb1) view;
                cb1Var.animate().cancel();
                cb1Var.animate().alpha(0.0f).setDuration(150L).setListener(new xi2(this, (byte) 29));
                return;
            default:
                ((ni6) viewGroup).s = null;
                cb1 cb1Var2 = (cb1) view;
                cb1Var2.animate().cancel();
                cb1Var2.animate().alpha(0.0f).setDuration(150L).setListener(new qo4(this, (byte) 21));
                return;
        }
    }
}
