package defpackage;

import android.content.Context;
public final class dq7 extends tca {
    public final byte n;

    public dq7(Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return nm.M(48.0f);
                }
                return nm.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return nm.M(48.0f);
                }
                return nm.M(54.0f);
        }
    }
}
