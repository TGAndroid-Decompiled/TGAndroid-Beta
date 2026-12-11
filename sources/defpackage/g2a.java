package defpackage;

import android.view.View;
public final class g2a implements View.OnClickListener {
    public final byte a;
    public final l2a b;

    public g2a(l2a l2aVar, byte b) {
        this.a = b;
        this.b = l2aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        l2a l2aVar = this.b;
        switch (b) {
            case 0:
                l2aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                l2aVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
