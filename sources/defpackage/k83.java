package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class k83 extends d93 {
    public final byte T;
    public final FrameLayout U;

    public k83(FrameLayout frameLayout, Context context, byte b) {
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
                return n83.a((n83) frameLayout);
            default:
                return s83.a((s83) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                return n83.b((n83) frameLayout);
            default:
                return s83.b((s83) frameLayout);
        }
    }
}
