package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class cb extends yi2 {
    public final byte d;
    public final ViewGroup e;

    public cb(ux4 ux4Var, Context context, s83 s83Var) {
        super(24, s83Var, context);
        this.d = (byte) 2;
        this.e = ux4Var;
    }

    @Override
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((fb) viewGroup).invalidate();
                return;
            case 1:
                super.invalidate();
                ((ji3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((ux4) viewGroup).invalidate();
                return;
        }
    }

    public cb(ViewGroup viewGroup, Context context, rxb rxbVar, byte b) {
        super(21, rxbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
