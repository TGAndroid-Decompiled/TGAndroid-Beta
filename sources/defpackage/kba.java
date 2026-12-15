package defpackage;

import android.view.View;
public final class kba implements View.OnClickListener {
    public final byte a;
    public final oba b;

    public kba(oba obaVar, byte b) {
        this.a = b;
        this.b = obaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oba obaVar = this.b;
        switch (b) {
            case 0:
                obaVar.V1.clear();
                obaVar.P1.d.b(true);
                obaVar.d1(true, false);
                return;
            default:
                obaVar.Y0(false);
                return;
        }
    }
}
