package defpackage;

import android.view.View;
public final class p2a implements View.OnClickListener {
    public final byte a;
    public final u2a b;

    public p2a(u2a u2aVar, byte b) {
        this.a = b;
        this.b = u2aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        u2a u2aVar = this.b;
        switch (b) {
            case 0:
                u2aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                u2aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
