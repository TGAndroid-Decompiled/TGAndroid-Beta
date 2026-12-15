package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class i91 extends FrameLayout {
    public final eg9 a;

    public i91(eg9 eg9Var, Context context) {
        super(context);
        this.a = eg9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(eg9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
