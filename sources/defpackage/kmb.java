package defpackage;

import android.content.Context;
public final class kmb extends gp5 {
    public final smb a;

    public kmb(smb smbVar, Context context) {
        super(context);
        this.a = smbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
