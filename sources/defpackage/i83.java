package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class i83 extends b93 {
    public final byte T;
    public final FrameLayout U;

    public i83(FrameLayout frameLayout, Context context, byte b) {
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
                return l83.a((l83) frameLayout);
            default:
                return q83.a((q83) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                return l83.b((l83) frameLayout);
            default:
                return q83.b((q83) frameLayout);
        }
    }
}
