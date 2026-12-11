package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class f91 extends FrameLayout {
    public final ye9 a;

    public f91(ye9 ye9Var, Context context) {
        super(context);
        this.a = ye9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ye9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
