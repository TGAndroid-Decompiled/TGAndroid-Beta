package defpackage;

import android.view.View;
public final class d7a implements View.OnClickListener {
    public final byte a;
    public final h7a b;

    public d7a(h7a h7aVar, byte b) {
        this.a = b;
        this.b = h7aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h7a h7aVar = this.b;
        switch (b) {
            case 0:
                if (h7aVar.Z == null) {
                    h7aVar.dismiss();
                    return;
                }
                return;
            default:
                h7aVar.dismiss();
                return;
        }
    }
}
