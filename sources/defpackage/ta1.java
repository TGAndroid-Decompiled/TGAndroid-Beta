package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class ta1 extends FrameLayout {
    public final oo9 a;

    public ta1(oo9 oo9Var, Context context) {
        super(context);
        this.a = oo9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(oo9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
