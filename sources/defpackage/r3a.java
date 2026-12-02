package defpackage;

import android.view.View;
public final class r3a implements View.OnClickListener {
    public final byte a;
    public final v3a b;

    public r3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 0:
                if (v3aVar.Z == null) {
                    v3aVar.dismiss();
                    return;
                }
                return;
            default:
                v3aVar.dismiss();
                return;
        }
    }
}
