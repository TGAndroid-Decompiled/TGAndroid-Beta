package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class o91 extends FrameLayout {
    public final kf9 a;

    public o91(kf9 kf9Var, Context context) {
        super(context);
        this.a = kf9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(kf9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
