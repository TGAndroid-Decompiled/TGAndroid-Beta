package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class df4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public df4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((lf4) viewGroup).y = null;
                b91 b91Var = (b91) view;
                b91Var.animate().cancel();
                b91Var.animate().alpha(0.0f).setDuration(150L).setListener(new wh2(this, (byte) 22));
                return;
            default:
                ((g76) viewGroup).s = null;
                b91 b91Var2 = (b91) view;
                b91Var2.animate().cancel();
                b91Var2.animate().alpha(0.0f).setDuration(150L).setListener(new zb5(this, (byte) 12));
                return;
        }
    }
}
