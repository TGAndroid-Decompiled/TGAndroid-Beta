package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class g53 extends z53 {
    public final byte T;
    public final FrameLayout U;

    public g53(FrameLayout frameLayout, Context context, byte b) {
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
                return j53.a((j53) frameLayout);
            default:
                return o53.a((o53) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                return j53.b((j53) frameLayout);
            default:
                return o53.b((o53) frameLayout);
        }
    }
}
