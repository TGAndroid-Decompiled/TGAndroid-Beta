package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class p43 extends i53 {
    public final byte Q;
    public final FrameLayout R;

    public p43(FrameLayout frameLayout, Context context, byte b) {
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
                return s43.a((s43) frameLayout);
            default:
                return x43.a((x43) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return s43.b((s43) frameLayout);
            default:
                return x43.b((x43) frameLayout);
        }
    }
}
