package defpackage;

import android.view.View;
public final class l7a implements View.OnClickListener {
    public final byte a;
    public final p7a b;

    public l7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                p7aVar.V1.clear();
                p7aVar.P1.d.b(true);
                p7aVar.d1(true, false);
                return;
            default:
                p7aVar.Y0(false);
                return;
        }
    }
}
