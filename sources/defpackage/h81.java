package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class h81 extends FrameLayout {
    public final tb9 a;

    public h81(tb9 tb9Var, Context context) {
        super(context);
        this.a = tb9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(tb9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
