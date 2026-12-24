package defpackage;

import android.view.View;
public final class m5a implements View.OnClickListener {
    public final byte a;
    public final r5a b;

    public m5a(r5a r5aVar, byte b) {
        this.a = b;
        this.b = r5aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        r5a r5aVar = this.b;
        switch (b) {
            case 0:
                r5aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                r5aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
