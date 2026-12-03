package defpackage;

import android.view.View;
public final class b0a implements View.OnClickListener {
    public final byte a;
    public final g0a b;

    public b0a(g0a g0aVar, byte b) {
        this.a = b;
        this.b = g0aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g0a g0aVar = this.b;
        switch (b) {
            case 0:
                g0aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                g0aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
