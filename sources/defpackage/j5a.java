package defpackage;

import android.view.View;
public final class j5a implements View.OnClickListener {
    public final byte a;
    public final n5a b;

    public j5a(n5a n5aVar, byte b) {
        this.a = b;
        this.b = n5aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        n5a n5aVar = this.b;
        switch (b) {
            case 0:
                if (n5aVar.Z == null) {
                    n5aVar.dismiss();
                    return;
                }
                return;
            default:
                n5aVar.dismiss();
                return;
        }
    }
}
