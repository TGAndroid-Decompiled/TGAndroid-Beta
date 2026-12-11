package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class p53 extends i63 {
    public final byte Q;
    public final FrameLayout R;

    public p53(FrameLayout frameLayout, Context context, byte b) {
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
                return s53.a((s53) frameLayout);
            default:
                return x53.a((x53) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return s53.b((s53) frameLayout);
            default:
                return x53.b((x53) frameLayout);
        }
    }
}
