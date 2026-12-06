package defpackage;

import android.view.View;
public final class u1a implements View.OnClickListener {
    public final byte a;
    public final z1a b;

    public u1a(z1a z1aVar, byte b) {
        this.a = b;
        this.b = z1aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        z1a z1aVar = this.b;
        switch (b) {
            case 0:
                z1aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                z1aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
