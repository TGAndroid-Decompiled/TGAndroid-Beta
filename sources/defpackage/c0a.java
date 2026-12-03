package defpackage;

import android.view.View;
public final class c0a implements View.OnClickListener {
    public final byte a;
    public final h0a b;

    public c0a(h0a h0aVar, byte b) {
        this.a = b;
        this.b = h0aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                h0aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
