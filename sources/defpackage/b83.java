package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class b83 extends u83 {
    public final byte T;
    public final FrameLayout U;

    public b83(FrameLayout frameLayout, Context context, byte b) {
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
                return e83.a((e83) frameLayout);
            default:
                return j83.a((j83) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                return e83.b((e83) frameLayout);
            default:
                return j83.b((j83) frameLayout);
        }
    }
}
