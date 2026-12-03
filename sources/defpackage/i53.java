package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class i53 extends b63 {
    public final byte Q;
    public final FrameLayout R;

    public i53(FrameLayout frameLayout, Context context, byte b) {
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
                return l53.a((l53) frameLayout);
            default:
                return q53.a((q53) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return l53.b((l53) frameLayout);
            default:
                return q53.b((q53) frameLayout);
        }
    }
}
