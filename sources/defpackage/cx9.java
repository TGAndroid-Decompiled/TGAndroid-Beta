package defpackage;

import android.view.View;
public final class cx9 implements View.OnClickListener {
    public final byte a;
    public final hx9 b;

    public cx9(hx9 hx9Var, byte b) {
        this.a = b;
        this.b = hx9Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hx9 hx9Var = this.b;
        switch (b) {
            case 0:
                hx9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                hx9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
