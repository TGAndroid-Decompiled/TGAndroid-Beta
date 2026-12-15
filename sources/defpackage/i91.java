package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class i91 extends FrameLayout {
    public final gg9 a;

    public i91(gg9 gg9Var, Context context) {
        super(context);
        this.a = gg9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(gg9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
