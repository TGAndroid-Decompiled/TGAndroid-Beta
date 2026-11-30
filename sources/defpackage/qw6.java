package defpackage;

import android.view.View;
public final class qw6 implements View.OnClickListener {
    public final byte a;
    public final ax6 b;

    public qw6(ax6 ax6Var, byte b) {
        this.a = b;
        this.b = ax6Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ax6 ax6Var = this.b;
        switch (b) {
            case 0:
                ax6Var.dismiss();
                return;
            default:
                if (ax6Var.r.g()) {
                    ax6Var.f.getClass();
                    px6.j(2);
                }
                ax6Var.dismiss();
                return;
        }
    }
}
