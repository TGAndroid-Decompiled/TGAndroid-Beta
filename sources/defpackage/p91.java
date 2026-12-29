package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class p91 extends FrameLayout {
    public final ch9 a;

    public p91(ch9 ch9Var, Context context) {
        super(context);
        this.a = ch9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ch9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
