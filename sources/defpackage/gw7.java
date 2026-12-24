package defpackage;

import android.content.Context;
public final class gw7 extends jla {
    public final byte n;

    public gw7(Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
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
