package defpackage;

import android.view.View;
public final class q3a implements View.OnClickListener {
    public final byte a;
    public final u3a b;

    public q3a(u3a u3aVar, byte b) {
        this.a = b;
        this.b = u3aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        u3a u3aVar = this.b;
        switch (b) {
            case 0:
                if (u3aVar.Z == null) {
                    u3aVar.dismiss();
                    return;
                }
                return;
            default:
                u3aVar.dismiss();
                return;
        }
    }
}
