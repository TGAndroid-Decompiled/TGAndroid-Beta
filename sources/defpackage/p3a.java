package defpackage;

import android.view.View;
public final class p3a implements View.OnClickListener {
    public final byte a;
    public final u3a b;

    public p3a(u3a u3aVar, byte b) {
        this.a = b;
        this.b = u3aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        u3a u3aVar = this.b;
        switch (b) {
            case 0:
                u3aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                u3aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
