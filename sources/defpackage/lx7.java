package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class lx7 extends FrameLayout {
    public final FrameLayout a;

    public lx7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, zdf.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
