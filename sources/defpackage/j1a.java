package defpackage;

import android.view.View;
public final class j1a implements View.OnClickListener {
    public final byte a;
    public final o1a b;

    public j1a(o1a o1aVar, byte b) {
        this.a = b;
        this.b = o1aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                o1aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                o1aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
