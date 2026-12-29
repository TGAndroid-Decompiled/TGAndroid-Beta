package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class ab extends ki2 {
    public final byte d;
    public final ViewGroup e;

    public ab(zy4 zy4Var, Context context, y73 y73Var) {
        super(24, y73Var, context);
        this.d = (byte) 2;
        this.e = zy4Var;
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
                ((yi3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((zy4) viewGroup).invalidate();
                return;
        }
    }

    public ab(ViewGroup viewGroup, Context context, ule uleVar, byte b) {
        super(21, uleVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
