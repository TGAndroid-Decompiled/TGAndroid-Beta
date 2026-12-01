package defpackage;

import android.view.View;
public final class iz9 implements View.OnClickListener {
    public final byte a;
    public final nz9 b;

    public iz9(nz9 nz9Var, byte b) {
        this.a = b;
        this.b = nz9Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nz9 nz9Var = this.b;
        switch (b) {
            case 0:
                nz9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                nz9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
