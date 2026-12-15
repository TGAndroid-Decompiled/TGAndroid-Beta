package defpackage;

import android.view.View;
public final class c7a implements View.OnClickListener {
    public final byte a;
    public final g7a b;

    public c7a(g7a g7aVar, byte b) {
        this.a = b;
        this.b = g7aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g7a g7aVar = this.b;
        switch (b) {
            case 0:
                if (g7aVar.Z == null) {
                    g7aVar.dismiss();
                    return;
                }
                return;
            default:
                g7aVar.dismiss();
                return;
        }
    }
}
