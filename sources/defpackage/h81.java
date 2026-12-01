package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class h81 extends FrameLayout {
    public final ub9 a;

    public h81(ub9 ub9Var, Context context) {
        super(context);
        this.a = ub9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ub9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
