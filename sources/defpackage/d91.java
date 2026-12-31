package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class d91 extends FrameLayout {
    public final rb9 a;

    public d91(rb9 rb9Var, Context context) {
        super(context);
        this.a = rb9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(rb9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
