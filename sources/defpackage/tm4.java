package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
public final class tm4 implements PopupWindow.OnDismissListener {
    public final byte a;
    public final FrameLayout b;
    public final View c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public final ViewGroup e;

    public tm4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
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
                ((bn4) viewGroup).y = null;
                eb1 eb1Var = (eb1) view;
                eb1Var.animate().cancel();
                eb1Var.animate().alpha(0.0f).setDuration(150L).setListener(new zi2(this, (byte) 29));
                return;
            default:
                ((pi6) viewGroup).s = null;
                eb1 eb1Var2 = (eb1) view;
                eb1Var2.animate().cancel();
                eb1Var2.animate().alpha(0.0f).setDuration(150L).setListener(new so4(this, (byte) 21));
                return;
        }
    }
}
