package defpackage;

import android.view.View;
public final class jg8 implements View.OnClickListener {
    public final byte a;
    public final kg8 b;
    public final Runnable c;

    public jg8(kg8 kg8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = kg8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        kg8 kg8Var = this.b;
        switch (b) {
            case 0:
                ooa ooaVar = kg8Var.d;
                if (ooaVar.I) {
                    kg8Var.I = runnable;
                    ooaVar.a(true);
                    return;
                }
                return;
            default:
                ooa ooaVar2 = kg8Var.d;
                if (ooaVar2.I) {
                    kg8Var.I = runnable;
                    ooaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
