package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class r53 extends k63 {
    public final byte Q;
    public final FrameLayout R;

    public r53(FrameLayout frameLayout, Context context, byte b) {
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
                return u53.a((u53) frameLayout);
            default:
                return z53.a((z53) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return u53.b((u53) frameLayout);
            default:
                return z53.b((z53) frameLayout);
        }
    }
}
