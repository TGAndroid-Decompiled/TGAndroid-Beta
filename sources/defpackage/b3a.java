package defpackage;

import android.view.View;
public final class b3a implements View.OnClickListener {
    public final byte a;
    public final f3a b;

    public b3a(f3a f3aVar, byte b) {
        this.a = b;
        this.b = f3aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        f3a f3aVar = this.b;
        switch (b) {
            case 0:
                if (f3aVar.Z == null) {
                    f3aVar.dismiss();
                    return;
                }
                return;
            default:
                f3aVar.dismiss();
                return;
        }
    }
}
