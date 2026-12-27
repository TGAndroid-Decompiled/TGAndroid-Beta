package defpackage;

import android.view.View;
public final class qt0 implements View.OnClickListener {
    public final byte a;
    public final yt0 b;

    public qt0(yt0 yt0Var, byte b) {
        this.a = b;
        this.b = yt0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        yt0 yt0Var = this.b;
        switch (b) {
            case 0:
                tya tyaVar = yt0Var.J;
                zob zobVar = yt0Var.a;
                if (zobVar == null) {
                    str = "";
                } else {
                    str = zobVar.E;
                }
                tyaVar.a(str);
                return;
            default:
                yt0Var.J.b(yt0Var.a.E);
                return;
        }
    }
}
