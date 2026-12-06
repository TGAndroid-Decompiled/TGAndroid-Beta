package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class hh4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public hh4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((ph4) viewGroup).y = null;
                e91 e91Var = (e91) view;
                e91Var.animate().cancel();
                e91Var.animate().alpha(0.0f).setDuration(150L).setListener(new ji2(this, (byte) 26));
                return;
            default:
                ((w96) viewGroup).s = null;
                e91 e91Var2 = (e91) view;
                e91Var2.animate().cancel();
                e91Var2.animate().alpha(0.0f).setDuration(150L).setListener(new xw4(this, (byte) 16));
                return;
        }
    }
}
