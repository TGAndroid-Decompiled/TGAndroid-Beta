package defpackage;

import android.view.View;
public final class jy9 implements View.OnClickListener {
    public final byte a;
    public final oy9 b;

    public jy9(oy9 oy9Var, byte b) {
        this.a = b;
        this.b = oy9Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oy9 oy9Var = this.b;
        switch (b) {
            case 0:
                oy9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                oy9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
