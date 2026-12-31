package defpackage;

import android.view.View;
public final class ty9 implements View.OnClickListener {
    public final byte a;
    public final yy9 b;

    public ty9(yy9 yy9Var, byte b) {
        this.a = b;
        this.b = yy9Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yy9 yy9Var = this.b;
        switch (b) {
            case 0:
                yy9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                yy9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
