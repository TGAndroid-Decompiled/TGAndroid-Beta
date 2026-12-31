package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class r33 extends k43 {
    public final byte T;
    public final FrameLayout U;

    public r33(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.T = b;
        this.U = frameLayout;
    }

    @Override
    public final int getCurrentHeight() {
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                return u33.a((u33) frameLayout);
            default:
                return z33.a((z33) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                return u33.b((u33) frameLayout);
            default:
                return z33.b((z33) frameLayout);
        }
    }
}
