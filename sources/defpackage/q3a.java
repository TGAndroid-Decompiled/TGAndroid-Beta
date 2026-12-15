package defpackage;

import android.view.View;
public final class q3a implements View.OnClickListener {
    public final byte a;
    public final v3a b;

    public q3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 0:
                v3aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                v3aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
