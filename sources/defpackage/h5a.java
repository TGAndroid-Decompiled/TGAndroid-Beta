package defpackage;

import android.view.View;
public final class h5a implements View.OnClickListener {
    public final byte a;
    public final l5a b;

    public h5a(l5a l5aVar, byte b) {
        this.a = b;
        this.b = l5aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.Z1.clear();
                l5aVar.T1.d.b(true);
                l5aVar.j1(true, false);
                return;
            default:
                l5aVar.e1(false);
                return;
        }
    }
}
