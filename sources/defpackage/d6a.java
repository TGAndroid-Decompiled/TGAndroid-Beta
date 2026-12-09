package defpackage;

import android.view.View;
public final class d6a implements View.OnClickListener {
    public final byte a;
    public final h6a b;

    public d6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                if (h6aVar.Z == null) {
                    h6aVar.dismiss();
                    return;
                }
                return;
            default:
                h6aVar.dismiss();
                return;
        }
    }
}
