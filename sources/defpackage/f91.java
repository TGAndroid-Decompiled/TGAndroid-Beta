package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class f91 extends FrameLayout {
    public final hf9 a;

    public f91(hf9 hf9Var, Context context) {
        super(context);
        this.a = hf9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(hf9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
