package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class cb extends yi2 {
    public final byte d;
    public final ViewGroup e;

    public cb(wx4 wx4Var, Context context, s83 s83Var) {
        super(24, s83Var, context);
        this.d = (byte) 2;
        this.e = wx4Var;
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
                ((ki3) viewGroup).invalidate();
                return;
            default:
                super.invalidate();
                ((wx4) viewGroup).invalidate();
                return;
        }
    }

    public cb(ViewGroup viewGroup, Context context, yxb yxbVar, byte b) {
        super(21, yxbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
