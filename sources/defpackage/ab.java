package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class ab extends ji2 {
    public final byte d;
    public final ViewGroup e;

    public ab(yy4 yy4Var, Context context, x73 x73Var) {
        super(24, x73Var, context);
        this.d = (byte) 2;
        this.e = yy4Var;
    }

    @Override
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((db) viewGroup).invalidate();
                return;
            case 1:
                super.invalidate();
                ((xi3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((yy4) viewGroup).invalidate();
                return;
        }
    }

    public ab(ViewGroup viewGroup, Context context, wie wieVar, byte b) {
        super(21, wieVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
