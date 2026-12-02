package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class tg4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public tg4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((bh4) viewGroup).y = null;
                y81 y81Var = (y81) view;
                y81Var.animate().cancel();
                y81Var.animate().alpha(0.0f).setDuration(150L).setListener(new ei2(this, (byte) 22));
                return;
            default:
                ((g96) viewGroup).s = null;
                y81 y81Var2 = (y81) view;
                y81Var2.animate().cancel();
                y81Var2.animate().alpha(0.0f).setDuration(150L).setListener(new ae5(this, (byte) 12));
                return;
        }
    }
}
