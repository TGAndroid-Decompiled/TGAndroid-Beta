package defpackage;

import android.content.Context;
public final class sv7 extends ika {
    public final byte n;

    public sv7(Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return cn.M(48.0f);
                }
                return cn.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return cn.M(48.0f);
                }
                return cn.M(54.0f);
        }
    }
}
