package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class d63 extends w63 {
    public final byte Q;
    public final FrameLayout R;

    public d63(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override
    public final int getCurrentHeight() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return g63.a((g63) frameLayout);
            default:
                return l63.a((l63) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return g63.b((g63) frameLayout);
            default:
                return l63.b((l63) frameLayout);
        }
    }
}
