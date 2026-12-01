package defpackage;

import android.view.View;
public final class lz9 implements View.OnClickListener {
    public final byte a;
    public final qz9 b;

    public lz9(qz9 qz9Var, byte b) {
        this.a = b;
        this.b = qz9Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qz9 qz9Var = this.b;
        switch (b) {
            case 0:
                qz9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                qz9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
