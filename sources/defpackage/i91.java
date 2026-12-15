package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class i91 extends FrameLayout {
    public final ag9 a;

    public i91(ag9 ag9Var, Context context) {
        super(context);
        this.a = ag9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ag9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
