package defpackage;

import android.content.Context;
public final class to7 extends rba {
    public final byte n;

    public to7(Context context, rxb rxbVar, byte b) {
        super(context, rxbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return bm.M(48.0f);
                }
                return bm.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return bm.M(48.0f);
                }
                return bm.M(54.0f);
        }
    }
}
