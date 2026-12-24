package defpackage;

import android.content.Context;
public final class bq7 extends sda {
    public final byte n;

    public bq7(Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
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
