package defpackage;

import android.view.View;
public final class v5a implements View.OnClickListener {
    public final byte a;
    public final z5a b;

    public v5a(z5a z5aVar, byte b) {
        this.a = b;
        this.b = z5aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        z5a z5aVar = this.b;
        switch (b) {
            case 0:
                if (z5aVar.Z == null) {
                    z5aVar.dismiss();
                    return;
                }
                return;
            default:
                z5aVar.dismiss();
                return;
        }
    }
}
