package defpackage;

import android.view.View;
public final class qba implements View.OnClickListener {
    public final byte a;
    public final uba b;

    public qba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                ubaVar.V1.clear();
                ubaVar.P1.d.b(true);
                ubaVar.d1(true, false);
                return;
            default:
                ubaVar.Y0(false);
                return;
        }
    }
}
