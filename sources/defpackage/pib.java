package defpackage;

import android.view.View;
public final class pib implements View.OnClickListener {
    public final byte a;
    public final uib b;

    public pib(uib uibVar, byte b) {
        this.a = b;
        this.b = uibVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uib uibVar = this.b;
        switch (b) {
            case 0:
                uibVar.V0();
                return;
            default:
                uibVar.Y0();
                return;
        }
    }
}
