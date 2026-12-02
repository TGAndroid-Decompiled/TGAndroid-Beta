package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class t81 extends FrameLayout {
    public final mc9 a;

    public t81(mc9 mc9Var, Context context) {
        super(context);
        this.a = mc9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(mc9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
