package defpackage;

import android.content.Context;
public final class en7 extends z9a {
    public final byte n;

    public en7(Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return ul.M(48.0f);
                }
                return ul.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return ul.M(48.0f);
                }
                return ul.M(54.0f);
        }
    }
}
