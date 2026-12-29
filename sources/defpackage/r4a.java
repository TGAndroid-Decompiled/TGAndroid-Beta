package defpackage;

import android.view.View;
public final class r4a implements View.OnClickListener {
    public final byte a;
    public final w4a b;

    public r4a(w4a w4aVar, byte b) {
        this.a = b;
        this.b = w4aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        w4a w4aVar = this.b;
        switch (b) {
            case 0:
                w4aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                w4aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
