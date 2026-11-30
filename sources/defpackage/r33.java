package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class r33 extends k43 {
    public final byte Q;
    public final FrameLayout R;

    public r33(FrameLayout frameLayout, Context context, byte b) {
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
                return u33.a((u33) frameLayout);
            default:
                return z33.a((z33) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return u33.b((u33) frameLayout);
            default:
                return z33.b((z33) frameLayout);
        }
    }
}
