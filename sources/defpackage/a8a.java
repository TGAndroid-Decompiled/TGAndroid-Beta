package defpackage;

import android.view.View;
public final class a8a implements View.OnClickListener {
    public final byte a;
    public final e8a b;

    public a8a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                e8aVar.V1.clear();
                e8aVar.P1.d.b(true);
                e8aVar.d1(true, false);
                return;
            default:
                e8aVar.Y0(false);
                return;
        }
    }
}
