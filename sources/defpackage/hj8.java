package defpackage;

import android.view.View;
public final class hj8 implements View.OnClickListener {
    public final byte a;
    public final ij8 b;
    public final Runnable c;

    public hj8(ij8 ij8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ij8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ij8 ij8Var = this.b;
        switch (b) {
            case 0:
                yoa yoaVar = ij8Var.d;
                if (yoaVar.L) {
                    ij8Var.L = runnable;
                    yoaVar.a(true);
                    return;
                }
                return;
            default:
                yoa yoaVar2 = ij8Var.d;
                if (yoaVar2.L) {
                    ij8Var.L = runnable;
                    yoaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
