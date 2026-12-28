package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class f53 extends y53 {
    public final byte T;
    public final FrameLayout U;

    public f53(FrameLayout frameLayout, Context context, byte b) {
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
                return i53.a((i53) frameLayout);
            default:
                return n53.a((n53) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                return i53.b((i53) frameLayout);
            default:
                return n53.b((n53) frameLayout);
        }
    }
}
