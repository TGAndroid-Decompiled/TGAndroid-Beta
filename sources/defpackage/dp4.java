package defpackage;

import android.view.View;
public final class dp4 implements View.OnClickListener {
    public final byte a;
    public final np4 b;

    public dp4(np4 np4Var, byte b) {
        this.a = b;
        this.b = np4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        np4 np4Var = this.b;
        switch (b) {
            case 0:
                np4Var.f();
                return;
            case 1:
                np4Var.f();
                return;
            default:
                np4Var.f();
                return;
        }
    }
}
