package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class rg4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public rg4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((yg4) viewGroup).y = null;
                i91 i91Var = (i91) view;
                i91Var.animate().cancel();
                i91Var.animate().alpha(0.0f).setDuration(150L).setListener(new qg4(this, (byte) 0));
                return;
            default:
                ((w86) viewGroup).s = null;
                i91 i91Var2 = (i91) view;
                i91Var2.animate().cancel();
                i91Var2.animate().alpha(0.0f).setDuration(150L).setListener(new qg4(this, (byte) 22));
                return;
        }
    }
}
