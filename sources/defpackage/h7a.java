package defpackage;

import android.view.View;
public final class h7a implements View.OnClickListener {
    public final byte a;
    public final l7a b;

    public h7a(l7a l7aVar, byte b) {
        this.a = b;
        this.b = l7aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                l7aVar.V1.clear();
                l7aVar.P1.d.b(true);
                l7aVar.d1(true, false);
                return;
            default:
                l7aVar.Y0(false);
                return;
        }
    }
}
