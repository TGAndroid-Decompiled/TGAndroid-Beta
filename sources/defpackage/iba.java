package defpackage;

import android.view.View;
public final class iba implements View.OnClickListener {
    public final byte a;
    public final nba b;

    public iba(nba nbaVar, byte b) {
        this.a = b;
        this.b = nbaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nba nbaVar = this.b;
        switch (b) {
            case 0:
                nbaVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                nbaVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
