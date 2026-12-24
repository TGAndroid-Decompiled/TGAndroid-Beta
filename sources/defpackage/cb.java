package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class cb extends fl2 {
    public final byte d;
    public final ViewGroup e;

    public cb(e35 e35Var, Context context, cb3 cb3Var) {
        super(24, cb3Var, context);
        this.d = (byte) 2;
        this.e = e35Var;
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
                ((cm3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((e35) viewGroup).invalidate();
                return;
        }
    }

    public cb(ViewGroup viewGroup, Context context, h8c h8cVar, byte b) {
        super(21, h8cVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
