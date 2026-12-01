package defpackage;

import android.view.View;
public final class k7a implements View.OnClickListener {
    public final byte a;
    public final o7a b;

    public k7a(o7a o7aVar, byte b) {
        this.a = b;
        this.b = o7aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o7a o7aVar = this.b;
        switch (b) {
            case 0:
                o7aVar.V1.clear();
                o7aVar.P1.d.b(true);
                o7aVar.d1(true, false);
                return;
            default:
                o7aVar.Y0(false);
                return;
        }
    }
}
