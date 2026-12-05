package defpackage;

import android.view.View;
public final class h9a implements View.OnClickListener {
    public final byte a;
    public final l9a b;

    public h9a(l9a l9aVar, byte b) {
        this.a = b;
        this.b = l9aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                l9aVar.V1.clear();
                l9aVar.P1.d.b(true);
                l9aVar.d1(true, false);
                return;
            default:
                l9aVar.Y0(false);
                return;
        }
    }
}
