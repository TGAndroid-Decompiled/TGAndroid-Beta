package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class bb extends mi2 {
    public final byte d;
    public final ViewGroup e;

    public bb(gx4 gx4Var, Context context, e83 e83Var) {
        super(24, e83Var, context);
        this.d = (byte) 2;
        this.e = gx4Var;
    }

    @Override
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((eb) viewGroup).invalidate();
                return;
            case 1:
                super.invalidate();
                ((xh3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((gx4) viewGroup).invalidate();
                return;
        }
    }

    public bb(ViewGroup viewGroup, Context context, ewb ewbVar, byte b) {
        super(21, ewbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
