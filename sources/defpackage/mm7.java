package defpackage;

import android.content.Context;
public final class mm7 extends g8a {
    public final byte n;

    public mm7(Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return ol.M(48.0f);
                }
                return ol.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return ol.M(48.0f);
                }
                return ol.M(54.0f);
        }
    }
}
