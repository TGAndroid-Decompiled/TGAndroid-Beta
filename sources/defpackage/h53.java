package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class h53 extends a63 {
    public final byte Q;
    public final FrameLayout R;

    public h53(FrameLayout frameLayout, Context context, byte b) {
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
                return k53.a((k53) frameLayout);
            default:
                return p53.a((p53) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return k53.b((k53) frameLayout);
            default:
                return p53.b((p53) frameLayout);
        }
    }
}
