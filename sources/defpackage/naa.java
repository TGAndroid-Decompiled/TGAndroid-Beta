package defpackage;

import android.view.View;
public final class naa implements View.OnClickListener {
    public final byte a;
    public final raa b;

    public naa(raa raaVar, byte b) {
        this.a = b;
        this.b = raaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        raa raaVar = this.b;
        switch (b) {
            case 0:
                raaVar.V1.clear();
                raaVar.P1.d.b(true);
                raaVar.d1(true, false);
                return;
            default:
                raaVar.Y0(false);
                return;
        }
    }
}
