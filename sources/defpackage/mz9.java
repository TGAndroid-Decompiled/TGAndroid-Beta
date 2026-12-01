package defpackage;

import android.view.View;
public final class mz9 implements View.OnClickListener {
    public final byte a;
    public final rz9 b;

    public mz9(rz9 rz9Var, byte b) {
        this.a = b;
        this.b = rz9Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rz9 rz9Var = this.b;
        switch (b) {
            case 0:
                rz9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                rz9Var.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
