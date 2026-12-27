package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class cb extends wk2 {
    public final byte d;
    public final ViewGroup e;

    public cb(y25 y25Var, Context context, ua3 ua3Var) {
        super(24, ua3Var, context);
        this.d = (byte) 2;
        this.e = y25Var;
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
                ((vl3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((y25) viewGroup).invalidate();
                return;
        }
    }

    public cb(ViewGroup viewGroup, Context context, krd krdVar, byte b) {
        super(21, krdVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
