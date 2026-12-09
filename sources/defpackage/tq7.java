package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class tq7 extends FrameLayout {
    public final FrameLayout a;

    public tq7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, k1f.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
