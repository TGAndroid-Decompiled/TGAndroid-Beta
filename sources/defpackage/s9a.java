package defpackage;

import android.view.View;
public final class s9a implements View.OnClickListener {
    public final byte a;
    public final w9a b;

    public s9a(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                w9aVar.V1.clear();
                w9aVar.P1.d.b(true);
                w9aVar.d1(true, false);
                return;
            default:
                w9aVar.Y0(false);
                return;
        }
    }
}
