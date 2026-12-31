package defpackage;

import android.content.DialogInterface;
public final class ni3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final jl3 b;

    public ni3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.f4();
                return;
            case 1:
                if (jl3Var.b4 != null) {
                    jl3Var.getMessagesController().A4(0L, jl3Var.b4);
                    jl3Var.b4 = null;
                    jl3Var.p5();
                    return;
                }
                return;
            case 2:
                jl3Var.H3(true);
                return;
            default:
                jl3Var.H3(true);
                return;
        }
    }
}
