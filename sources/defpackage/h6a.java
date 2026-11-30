package defpackage;

import android.view.View;
public final class h6a implements View.OnClickListener {
    public final byte a;
    public final l6a b;

    public h6a(l6a l6aVar, byte b) {
        this.a = b;
        this.b = l6aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        l6a l6aVar = this.b;
        switch (b) {
            case 0:
                l6aVar.Z1.clear();
                l6aVar.T1.d.b(true);
                l6aVar.j1(true, false);
                return;
            default:
                l6aVar.e1(false);
                return;
        }
    }
}
