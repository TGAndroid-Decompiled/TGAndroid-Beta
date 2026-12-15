package defpackage;

import android.view.View;
public final class nba implements View.OnClickListener {
    public final byte a;
    public final rba b;

    public nba(rba rbaVar, byte b) {
        this.a = b;
        this.b = rbaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rba rbaVar = this.b;
        switch (b) {
            case 0:
                rbaVar.V1.clear();
                rbaVar.P1.d.b(true);
                rbaVar.d1(true, false);
                return;
            default:
                rbaVar.Y0(false);
                return;
        }
    }
}
