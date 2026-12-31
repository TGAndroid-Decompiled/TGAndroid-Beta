package defpackage;

import android.view.View;
public final class vca implements View.OnClickListener {
    public final byte a;
    public final ykb b;
    public final jb1 c;

    public vca(jb1 jb1Var, ykb ykbVar, byte b) {
        this.a = b;
        this.c = jb1Var;
        this.b = ykbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ykb ykbVar = this.b;
        jb1 jb1Var = this.c;
        switch (b) {
            case 0:
                jb1Var.y0(ykbVar.country);
                return;
            default:
                jb1Var.y0(ykbVar.ip);
                return;
        }
    }
}
