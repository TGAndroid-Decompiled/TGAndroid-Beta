package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class cb extends ck2 {
    public final byte d;
    public final ViewGroup e;

    public cb(a25 a25Var, Context context, y93 y93Var) {
        super(24, y93Var, context);
        this.d = (byte) 2;
        this.e = a25Var;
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
                ((yk3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((a25) viewGroup).invalidate();
                return;
        }
    }

    public cb(ViewGroup viewGroup, Context context, f6c f6cVar, byte b) {
        super(21, f6cVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
