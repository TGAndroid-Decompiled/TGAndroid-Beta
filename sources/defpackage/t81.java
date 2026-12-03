package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class t81 extends FrameLayout {
    public final lc9 a;

    public t81(lc9 lc9Var, Context context) {
        super(context);
        this.a = lc9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(lc9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
