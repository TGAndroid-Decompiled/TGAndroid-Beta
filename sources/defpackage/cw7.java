package defpackage;

import android.content.Context;
public final class cw7 extends bla {
    public final byte n;

    public cw7(Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return an.M(48.0f);
                }
                return an.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return an.M(48.0f);
                }
                return an.M(54.0f);
        }
    }
}
