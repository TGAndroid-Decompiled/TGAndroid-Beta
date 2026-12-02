package defpackage;

import android.content.Context;
public final class nm7 extends h8a {
    public final byte n;

    public nm7(Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return ol.M(48.0f);
                }
                return ol.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return ol.M(48.0f);
                }
                return ol.M(54.0f);
        }
    }
}
