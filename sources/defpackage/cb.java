package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class cb extends yi2 {
    public final byte d;
    public final ViewGroup e;

    public cb(dy4 dy4Var, Context context, n83 n83Var) {
        super(24, n83Var, context);
        this.d = (byte) 2;
        this.e = dy4Var;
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
                ((ii3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((dy4) viewGroup).invalidate();
                return;
        }
    }

    public cb(ViewGroup viewGroup, Context context, k0c k0cVar, byte b) {
        super(21, k0cVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
