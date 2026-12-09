package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class cb extends mi2 {
    public final byte d;
    public final ViewGroup e;

    public cb(ix4 ix4Var, Context context, g83 g83Var) {
        super(24, g83Var, context);
        this.d = (byte) 2;
        this.e = ix4Var;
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
                ((yh3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((ix4) viewGroup).invalidate();
                return;
        }
    }

    public cb(ViewGroup viewGroup, Context context, iwb iwbVar, byte b) {
        super(21, iwbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
