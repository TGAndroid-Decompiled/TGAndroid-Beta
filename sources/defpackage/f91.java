package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class f91 extends FrameLayout {
    public final bi9 a;

    public f91(bi9 bi9Var, Context context) {
        super(context);
        this.a = bi9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(bi9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
