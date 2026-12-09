package defpackage;

import android.content.Context;
public final class ko7 extends uaa {
    public final byte n;

    public ko7(Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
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
