package defpackage;

import android.view.View;
public final class m3a implements View.OnClickListener {
    public final byte a;
    public final r3a b;

    public m3a(r3a r3aVar, byte b) {
        this.a = b;
        this.b = r3aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        r3a r3aVar = this.b;
        switch (b) {
            case 0:
                r3aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                r3aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
