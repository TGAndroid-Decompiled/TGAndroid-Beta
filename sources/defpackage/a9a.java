package defpackage;

import android.view.View;
public final class a9a implements View.OnClickListener {
    public final byte a;
    public final e9a b;

    public a9a(e9a e9aVar, byte b) {
        this.a = b;
        this.b = e9aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e9a e9aVar = this.b;
        switch (b) {
            case 0:
                if (e9aVar.Z == null) {
                    e9aVar.dismiss();
                    return;
                }
                return;
            default:
                e9aVar.dismiss();
                return;
        }
    }
}
