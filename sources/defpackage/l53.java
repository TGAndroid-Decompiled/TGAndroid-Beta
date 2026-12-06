package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class l53 extends e63 {
    public final byte Q;
    public final FrameLayout R;

    public l53(FrameLayout frameLayout, Context context, byte b) {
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
                return o53.a((o53) frameLayout);
            default:
                return t53.a((t53) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return o53.b((o53) frameLayout);
            default:
                return t53.b((t53) frameLayout);
        }
    }
}
