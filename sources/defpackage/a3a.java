package defpackage;

import android.view.View;
public final class a3a implements View.OnClickListener {
    public final byte a;
    public final e3a b;

    public a3a(e3a e3aVar, byte b) {
        this.a = b;
        this.b = e3aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e3a e3aVar = this.b;
        switch (b) {
            case 0:
                if (e3aVar.Z == null) {
                    e3aVar.dismiss();
                    return;
                }
                return;
            default:
                e3aVar.dismiss();
                return;
        }
    }
}
