package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class gq7 extends FrameLayout {
    public final FrameLayout a;

    public gq7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, b1f.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
