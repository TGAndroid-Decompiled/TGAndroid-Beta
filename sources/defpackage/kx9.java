package defpackage;

import android.view.View;
public final class kx9 implements View.OnClickListener {
    public final byte a;
    public final px9 b;

    public kx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                px9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                px9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
