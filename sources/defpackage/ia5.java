package defpackage;

import android.view.View;
public final class ia5 implements View.OnClickListener {
    public final byte a;
    public final xr7 b;

    public ia5(xr7 xr7Var, byte b) {
        this.a = b;
        this.b = xr7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xr7 xr7Var = this.b;
        switch (b) {
            case 0:
                xr7Var.dismiss();
                return;
            default:
                xr7Var.dismiss();
                return;
        }
    }
}
