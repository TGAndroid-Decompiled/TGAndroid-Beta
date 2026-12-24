package defpackage;

import android.view.View;
public final class lga implements View.OnClickListener {
    public final byte a;
    public final pga b;

    public lga(pga pgaVar, byte b) {
        this.a = b;
        this.b = pgaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pga pgaVar = this.b;
        switch (b) {
            case 0:
                if (pgaVar.d0 == null) {
                    pgaVar.dismiss();
                    return;
                }
                return;
            default:
                pgaVar.dismiss();
                return;
        }
    }
}
