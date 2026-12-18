package defpackage;

import android.content.Context;
public final class uu7 extends qja {
    public final byte n;

    public uu7(Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return cm.M(48.0f);
                }
                return cm.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return cm.M(48.0f);
                }
                return cm.M(54.0f);
        }
    }
}
