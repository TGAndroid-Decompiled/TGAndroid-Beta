package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class u81 extends FrameLayout {
    public final td9 a;

    public u81(td9 td9Var, Context context) {
        super(context);
        this.a = td9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(td9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
