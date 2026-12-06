package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class bb extends ii2 {
    public final byte d;
    public final ViewGroup e;

    public bb(dx4 dx4Var, Context context, b83 b83Var) {
        super(24, b83Var, context);
        this.d = (byte) 2;
        this.e = dx4Var;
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
                ((sh3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((dx4) viewGroup).invalidate();
                return;
        }
    }

    public bb(ViewGroup viewGroup, Context context, nvb nvbVar, byte b) {
        super(21, nvbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
