package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class iy7 extends FrameLayout {
    public final FrameLayout a;

    public iy7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, eff.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
