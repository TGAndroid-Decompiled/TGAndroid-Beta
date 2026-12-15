package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class i91 extends FrameLayout {
    public final dg9 a;

    public i91(dg9 dg9Var, Context context) {
        super(context);
        this.a = dg9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(dg9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
