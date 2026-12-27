package defpackage;

import android.view.View;
public final class oca implements View.OnClickListener {
    public final byte a;
    public final tca b;

    public oca(tca tcaVar, byte b) {
        this.a = b;
        this.b = tcaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tca tcaVar = this.b;
        switch (b) {
            case 0:
                tcaVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                tcaVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
