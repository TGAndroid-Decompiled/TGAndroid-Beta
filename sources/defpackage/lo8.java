package defpackage;

import android.view.View;
public final class lo8 implements View.OnClickListener {
    public final byte a;
    public final mo8 b;
    public final Runnable c;

    public lo8(mo8 mo8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = mo8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mxa mxaVar = mo8Var.d;
                if (mxaVar.I) {
                    mo8Var.I = runnable;
                    mxaVar.a(true);
                    return;
                }
                return;
            default:
                mxa mxaVar2 = mo8Var.d;
                if (mxaVar2.I) {
                    mo8Var.I = runnable;
                    mxaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
