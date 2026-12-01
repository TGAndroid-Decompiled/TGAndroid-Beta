package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class h81 extends FrameLayout {
    public final qb9 a;

    public h81(qb9 qb9Var, Context context) {
        super(context);
        this.a = qb9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(qb9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
