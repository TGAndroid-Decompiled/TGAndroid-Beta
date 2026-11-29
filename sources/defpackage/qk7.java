package defpackage;

import android.content.Context;
public final class qk7 extends o5a {
    public final byte n;

    public qk7(Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return hm.L(48.0f);
                }
                return hm.L(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return hm.L(48.0f);
                }
                return hm.L(54.0f);
        }
    }
}
