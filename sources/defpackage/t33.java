package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class t33 extends m43 {
    public final byte Q;
    public final FrameLayout R;

    public t33(FrameLayout frameLayout, Context context, byte b) {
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
                return w33.a((w33) frameLayout);
            default:
                return b43.a((b43) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return w33.b((w33) frameLayout);
            default:
                return b43.b((b43) frameLayout);
        }
    }
}
