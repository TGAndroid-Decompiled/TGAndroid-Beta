package defpackage;

import android.view.View;
public final class a5a implements View.OnClickListener {
    public final byte a;
    public final e5a b;

    public a5a(e5a e5aVar, byte b) {
        this.a = b;
        this.b = e5aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e5a e5aVar = this.b;
        switch (b) {
            case 0:
                e5aVar.Z1.clear();
                e5aVar.T1.d.b(true);
                e5aVar.j1(true, false);
                return;
            default:
                e5aVar.e1(false);
                return;
        }
    }
}
