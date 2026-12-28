package defpackage;

import android.view.View;
public final class i6a implements View.OnClickListener {
    public final byte a;
    public final n6a b;

    public i6a(n6a n6aVar, byte b) {
        this.a = b;
        this.b = n6aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 0:
                if (n6aVar.d0 == null) {
                    n6aVar.dismiss();
                    return;
                }
                return;
            default:
                n6aVar.dismiss();
                return;
        }
    }
}
