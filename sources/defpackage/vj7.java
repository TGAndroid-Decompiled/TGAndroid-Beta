package defpackage;

import android.content.Context;
public final class vj7 extends h5a {
    public final byte n;

    public vj7(Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.n = b;
    }

    @Override
    public final int getHeaderHeight() {
        switch (this.n) {
            case 0:
                if (getResources().getConfiguration().orientation == 2) {
                    return gl.M(48.0f);
                }
                return gl.M(54.0f);
            default:
                if (getResources().getConfiguration().orientation == 2) {
                    return gl.M(48.0f);
                }
                return gl.M(54.0f);
        }
    }
}
