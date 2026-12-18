package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class g73 extends z73 {
    public final byte T;
    public final FrameLayout U;

    public g73(FrameLayout frameLayout, Context context, byte b) {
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
                return j73.a((j73) frameLayout);
            default:
                return o73.a((o73) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                return j73.b((j73) frameLayout);
            default:
                return o73.b((o73) frameLayout);
        }
    }
}
