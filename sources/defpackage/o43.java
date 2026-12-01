package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class o43 extends h53 {
    public final byte Q;
    public final FrameLayout R;

    public o43(FrameLayout frameLayout, Context context, byte b) {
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
                return r43.a((r43) frameLayout);
            default:
                return w43.a((w43) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return r43.b((r43) frameLayout);
            default:
                return w43.b((w43) frameLayout);
        }
    }
}
